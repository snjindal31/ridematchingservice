package com.ecabs.ridematchingsvc.concurrency;

import com.ecabs.ridematchingsvc.application.impl.RideServiceImpl;
import com.ecabs.ridematchingsvc.domain.model.Driver;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.domain.model.Ride;
import com.ecabs.ridematchingsvc.infrastructure.store.InMemoryStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.*;

class RideConcurrencyTest {

    private RideServiceImpl rideService;
    private InMemoryStore store;

    @BeforeEach
    void setup() {
        store = new InMemoryStore();
        rideService = new RideServiceImpl(store);

        store.saveDriver(
                new Driver("D1", new Location(0,0), true)
        );
    }

    @Test
    void onlyOneThreadShouldAcquireDriver() throws Exception {

        int threads = 10;

        ExecutorService executor =
                Executors.newFixedThreadPool(threads);

        CountDownLatch latch = new CountDownLatch(1);

        List<Future<Ride>> futures = new ArrayList<>();

        for(int i=0;i<threads;i++){
            futures.add(
                    executor.submit(() -> {
                        latch.await();
                        try{
                            return rideService.requestRide(
                                    "R"+Thread.currentThread().getId(),
                                    new Location(0,0)
                            );
                        }catch(Exception e){
                            return null;
                        }
                    })
            );
        }

        latch.countDown();

        int success = 0;

        for(Future<Ride> f : futures){
            if(f.get()!=null) success++;
        }

        executor.shutdown();

        assertEquals(1, success);
    }

    @Test
    void tryAcquireShouldBeAtomic() {

        Driver driver =
                new Driver("D1", new Location(0,0), true);

        assertTrue(driver.tryAcquire());
        assertFalse(driver.tryAcquire());
    }
}
