
package com.ecabs.ridematchingsvc.infrastructure.store;

import com.ecabs.ridematchingsvc.domain.model.Driver;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.domain.model.Ride;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryStore {

    private final ConcurrentHashMap<String, Driver> drivers = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Ride> rides = new ConcurrentHashMap<>();

    // ===================== DRIVER =====================

    public void saveDriver(Driver driver) {
        drivers.put(driver.getId(), driver);
    }

    public Optional<Driver> findDriverById(String id) {
        return Optional.ofNullable(drivers.get(id));
    }

    public Collection<Driver> findAllDrivers() {
        return List.copyOf(drivers.values()); // defensive copy
    }

    public Driver upsertDriver(String id, Location location, boolean available) {
        return drivers.compute(id, (k, existing) -> {
            if (existing == null) {
                return new Driver(id, location, available);
            }

            // Always update location
            existing.setLocation(location);

            // Only update availability safely
            if (available) {
                // Only release if driver is already available OR was explicitly marked available
                // (Do NOT override an ongoing ride)
                if (existing.isAvailable()) {
                    existing.release(); // idempotent
                }
                // else: ignore — driver is on a ride
            }

            return existing;
        });
    }

    // ===================== RIDE =====================

    public void saveRide(Ride ride) {
        rides.put(ride.getId(), ride);
    }

    public Optional<Ride> findRideById(String id) {
        return Optional.ofNullable(rides.get(id));
    }

    public Collection<Ride> findAllRides() {
        return Collections.unmodifiableCollection(rides.values());
    }
}