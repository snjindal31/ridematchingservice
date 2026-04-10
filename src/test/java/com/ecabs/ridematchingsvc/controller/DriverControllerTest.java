package com.ecabs.ridematchingsvc.controller;

import com.ecabs.ridematchingsvc.application.DriverService;
import com.ecabs.ridematchingsvc.domain.model.Driver;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.dto.request.DriverRequest;
import com.ecabs.ridematchingsvc.dto.response.ApiResponse;
import com.ecabs.ridematchingsvc.dto.response.DriverResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class DriverControllerTest {

    @Mock
    private DriverService driverService;

    @InjectMocks
    private DriverController driverController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void registerDriverShouldCallService() {

        DriverRequest request =
                new DriverRequest("D1", 10, 20, true);

        driverController.registerDriver(request);

        verify(driverService).registerOrUpdateDriver("D1", new Location(10, 20), true);
    }

    @Test
    void shouldReturnNearestDrivers() {

        List<Driver> drivers = List.of(
                new Driver("D1", new Location(0,0), true)
        );

        when(driverService.getNearestDrivers(any(), eq(1)))
                .thenReturn(drivers);

        ResponseEntity<ApiResponse<List<DriverResponse>>> response =
                driverController.getNearestDrivers(0,0,1);

        assertEquals(1, response.getBody().getData().size());
    }
}
