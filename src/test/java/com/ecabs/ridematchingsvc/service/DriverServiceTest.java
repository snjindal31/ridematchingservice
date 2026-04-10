package com.ecabs.ridematchingsvc.service;

import com.ecabs.ridematchingsvc.application.impl.DriverServiceImpl;
import com.ecabs.ridematchingsvc.domain.model.Driver;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.infrastructure.store.InMemoryStore;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DriverServiceTest {

    @Mock
    private InMemoryStore store;

    @InjectMocks
    private DriverServiceImpl driverService;

    @Test
    void shouldRegisterDriver() {

        driverService.registerOrUpdateDriver("D1",new Location(10,20),true);

        verify(store).upsertDriver(
                eq("D1"),
                eq(new Location(10, 20)),
                eq(true));
    }

    @Test
    void shouldReturnNearestDrivers() {

        List<Driver> drivers = List.of(
                new Driver("D1", new Location(0,0), true),
                new Driver("D2", new Location(10,10), true)
        );

        when(store.findAllDrivers()).thenReturn(drivers);

        List<Driver> result =
                driverService.getNearestDrivers(new Location(1,1),1);

        assertEquals(1, result.size());
        assertEquals("D1", result.get(0).getId());
    }
}
