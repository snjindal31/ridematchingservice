package com.ecabs.ridematchingsvc.controller;

import com.ecabs.ridematchingsvc.application.DriverService;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.dto.request.DriverRequest;
import com.ecabs.ridematchingsvc.dto.response.ApiResponse;
import com.ecabs.ridematchingsvc.dto.response.DriverResponse;
import com.ecabs.ridematchingsvc.mapper.DriverMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DriverController {
    private static final Logger log = LoggerFactory.getLogger(DriverController.class);

    private final DriverService service;

    public DriverController(DriverService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> registerDriver(
            @RequestBody DriverRequest req) {

        service.registerOrUpdateDriver(
                req.getId(),
                new Location(req.getX(), req.getY()),
                req.isAvailable()
        );

        return ResponseEntity.ok(
                ApiResponse.successMessage("Driver registered/updated successfully")
        );
    }

    @GetMapping("/nearest")
    public ResponseEntity<ApiResponse<List<DriverResponse>>> getNearestDrivers(
            @RequestParam double x,
            @RequestParam double y,
            @RequestParam(defaultValue = "3") int limit) {

        List<DriverResponse> drivers = service
                .getNearestDrivers(new Location(x, y), limit)
                .stream()
                .map(DriverMapper::toResponse)
                .toList();

        return ResponseEntity.ok(
                ApiResponse.success(drivers, "Nearest drivers fetched successfully")
        );
    }
}