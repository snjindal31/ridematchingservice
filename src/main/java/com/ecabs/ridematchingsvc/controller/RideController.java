package com.ecabs.ridematchingsvc.controller;

import com.ecabs.ridematchingsvc.application.RideService;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.domain.model.Ride;
import com.ecabs.ridematchingsvc.dto.request.RideRequest;
import com.ecabs.ridematchingsvc.dto.response.ApiResponse;
import com.ecabs.ridematchingsvc.dto.response.RideResponse;
import com.ecabs.ridematchingsvc.mapper.RideMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rides")
public class RideController {
    private static final Logger log = LoggerFactory.getLogger(RideController.class);

    private final RideService service;

    public RideController(RideService service) {
        this.service = service;
    }

    @PostMapping("/request")
    public ResponseEntity<ApiResponse<RideResponse>> requestRide(
            @Valid @RequestBody RideRequest req) {

        Ride ride = service.requestRide(
                req.getRiderId(),
                new Location(req.getX(), req.getY())
        );

        return ResponseEntity.ok(
                ApiResponse.success(
                        RideMapper.toResponse(ride),
                        "Ride created successfully"
                )
        );
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<ApiResponse<Void>> completeRide(@PathVariable String id) {

        service.completeRide(id);

        return ResponseEntity.ok(
                ApiResponse.successMessage("Ride completed successfully")
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RideResponse>>> getRides(
            @RequestParam String riderId) {

        List<RideResponse> response = service.getRidesByRiderId(riderId)
                .stream()
                .map(RideMapper::toResponse)
                .toList();

        return ResponseEntity.ok(
                ApiResponse.success(response, "Rides fetched successfully")
        );
    }
}