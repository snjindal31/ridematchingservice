package com.ecabs.ridematchingsvc.application.impl;

import com.ecabs.ridematchingsvc.application.DriverService;
import com.ecabs.ridematchingsvc.domain.model.Driver;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.infrastructure.store.InMemoryStore;
import com.ecabs.ridematchingsvc.util.DistanceCalculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service
public class DriverServiceImpl implements DriverService {
    private static final Logger log = LoggerFactory.getLogger(DriverServiceImpl.class);

    private final InMemoryStore store;

    public DriverServiceImpl(InMemoryStore store) {
        this.store = store;
    }

    public void registerOrUpdateDriver(String id, Location location, boolean available) {
        store.upsertDriver(id, location, available);
    }

    public List<Driver> getNearestDrivers(Location location, int limit) {
        log.info("Finding nearest drivers | location=({}, {}) | limit={}",
                location.x(), location.y(), limit);

        return store.findAllDrivers().stream()
                .filter(Driver::isAvailable)
                .min(Comparator.comparing(d ->
                        DistanceCalculator.distance(d.getLocation(), location)))
                .stream().limit(limit)
                .toList();
    }

    public Collection<Driver> getAllDrivers() {
        return store.findAllDrivers();
    }
}
