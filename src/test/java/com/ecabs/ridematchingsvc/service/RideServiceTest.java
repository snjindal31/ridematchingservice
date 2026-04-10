package com.ecabs.ridematchingsvc.service;

import com.ecabs.ridematchingsvc.application.impl.RideServiceImpl;
import com.ecabs.ridematchingsvc.domain.model.Driver;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.domain.model.Ride;
import com.ecabs.ridematchingsvc.infrastructure.store.InMemoryStore;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RideServiceTest {

    @Mock
    private InMemoryStore store;

    @InjectMocks
    private RideServiceImpl rideService;

    @Test
    void shouldAssignNearestDriver() {

        Driver driver =
                new Driver("D1", new Location(0,0), true);

        when(store.findAllDrivers())
                .thenReturn(List.of(driver));

        Ride ride =
                rideService.requestRide("R1", new Location(0,0));

        assertNotNull(ride);
        assertEquals("D1", ride.getDriverId());

        verify(store).saveRide(any());
    }

    @Test
    void shouldThrowWhenNoDriverAvailable() {

        when(store.findAllDrivers())
                .thenReturn(List.of());

        assertThrows(RuntimeException.class,
                () -> rideService.requestRide("R1", new Location(0,0)));
    }
}
