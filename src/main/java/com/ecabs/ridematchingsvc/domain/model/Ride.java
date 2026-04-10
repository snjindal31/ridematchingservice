package com.ecabs.ridematchingsvc.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.util.concurrent.atomic.AtomicReference;

public class Ride {

    private final String id;
    private final String riderId;
    private final String driverId;
    private final Location pickupLocation;
    private final AtomicReference<RideStatus> status;

    public Ride(String id, String riderId, String driverId, Location pickupLocation, RideStatus status) {
        this.id = id;
        this.riderId = riderId;
        this.driverId = driverId;
        this.pickupLocation = pickupLocation;
        this.status  = new AtomicReference<>(status);
    }

    public boolean tryComplete() {
        return status.compareAndSet(RideStatus.REQUESTED, RideStatus.COMPLETED);
    }

    public String getId() {
        return id;
    }

    public String getRiderId() {
        return riderId;
    }

    public String getDriverId() {
        return driverId;
    }

    public Location getPickupLocation() {
        return pickupLocation;
    }

    public AtomicReference<RideStatus> getStatus() {
        return status;
    }
}