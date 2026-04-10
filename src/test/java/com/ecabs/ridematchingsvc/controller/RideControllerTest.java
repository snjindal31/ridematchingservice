package com.ecabs.ridematchingsvc.controller;

import com.ecabs.ridematchingsvc.application.RideService;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.domain.model.Ride;
import com.ecabs.ridematchingsvc.domain.model.RideStatus;
import com.ecabs.ridematchingsvc.dto.request.RideRequest;
import com.ecabs.ridematchingsvc.dto.response.ApiResponse;
import com.ecabs.ridematchingsvc.dto.response.RideResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.ResponseEntity;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class RideControllerTest {

    @Mock
    private RideService rideService;

    @InjectMocks
    private RideController rideController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void requestRideShouldReturnRideResponse() {

        Ride ride = new Ride("ride1", "R1", "D1", new Location(1,1), RideStatus.REQUESTED);

        when(rideService.requestRide(any(), any()))
                .thenReturn(ride);

        RideRequest request = new RideRequest("R1", 0, 0);

        ResponseEntity<ApiResponse<RideResponse>> response =
                rideController.requestRide(request);

        assertTrue(response.getBody().getMessage().contains("successfully"));
        assertEquals("D1", response.getBody().getData().driverId());

        verify(rideService).requestRide(any(), any());
    }

    @Test
    void completeRideShouldReturnSuccess() {

        doNothing().when(rideService).completeRide("ride1");

        ResponseEntity<ApiResponse<Void>> response =
                rideController.completeRide("ride1");

        assertTrue(response.getBody().getMessage().contains("successfully"));

        verify(rideService).completeRide("ride1");
    }
}
