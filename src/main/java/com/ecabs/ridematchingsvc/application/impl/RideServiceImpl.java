package com.ecabs.ridematchingsvc.application.impl;

import com.ecabs.ridematchingsvc.application.RideService;
import com.ecabs.ridematchingsvc.domain.model.Driver;
import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.domain.model.Ride;
import com.ecabs.ridematchingsvc.domain.model.RideStatus;
import com.ecabs.ridematchingsvc.exception.*;
import com.ecabs.ridematchingsvc.infrastructure.store.InMemoryStore;
import com.ecabs.ridematchingsvc.util.DistanceCalculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class RideServiceImpl implements RideService {

    private static final Logger log = LoggerFactory.getLogger(RideServiceImpl.class);

    private final InMemoryStore store;

    public RideServiceImpl(InMemoryStore store) {
        this.store = store;
    }

    public Ride requestRide(String riderId, Location pickup) {

        log.info("Ride requested | riderId={} | location=({}, {})",
                riderId, pickup.x(), pickup.y());

        List<Ride> allRides = getRidesByRiderId(riderId);

        allRides.stream().filter(ride ->
                        ride.getStatus().get() == RideStatus.REQUESTED).findAny()
                .ifPresent(ride -> {
                    throw new ActiveRideExistsException();
                });

        List<Driver> drivers = store.findAllDrivers().stream()
                .sorted(Comparator.comparing(d ->
                        DistanceCalculator.distance(d.getLocation(), pickup)))
                .toList();

        for (Driver driver : drivers) {
            Optional<Driver> assigned = store.findAllDrivers().stream()
                    .min(Comparator.comparing(d -> DistanceCalculator.distance(d.getLocation(), pickup)))
                    .filter(Driver::tryAcquire) // atomic check+set
                    .stream().findFirst();

            if(assigned.isPresent()){
                Ride ride = new Ride(
                        UUID.randomUUID().toString(),
                        riderId,
                        driver.getId(),
                        pickup,
                        RideStatus.REQUESTED
                );

                store.saveRide(ride);

                log.info("Driver assigned | rideId={} | driverId={} | riderId={}",
                        ride.getId(), driver.getId(), riderId);
                return ride;
            }
        }

        log.warn("No drivers available | riderId={}", riderId);
        throw new DriverNotAvailableException();
    }

    public void completeRide(String rideId) {

        log.info("Completing ride | rideId={}", rideId);

        Ride ride = store.findRideById(rideId)
                .orElseThrow(() -> new RideNotFoundException(rideId));

        if (!ride.tryComplete()) {
            throw new RideAlreadyCompleted();
        }

        Driver driver = store.findDriverById(ride.getDriverId())
                .orElseThrow(() -> new DriverNotFoundException(ride.getDriverId()));;

        driver.release();

        log.info("Ride completed | rideId={} | driverId={}",
                rideId, ride.getDriverId());
    }

    @Override
    public List<Ride> getRidesByRiderId(String riderId) {
        log.info("Getting all rides for riderId={}", riderId);

        return store.findAllRides().stream()
                .filter(ride -> ride.getRiderId().equals(riderId))
                .toList();
    }
}