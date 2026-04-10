
package com.ecabs.ridematchingsvc.domain.model;

import lombok.Getter;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class Driver {

    private final String id;
    private final AtomicBoolean available;
    private final AtomicReference<Location> location;

    public Driver(String id, Location location, boolean available) {
        this.id = id;
        this.location = new AtomicReference<>(location);
        this.available  = new AtomicBoolean(available);
    }

    public boolean tryAcquire() {
        return available.compareAndSet(true, false);
    }

    public void release() {
        available.set(true);
    }

    public void setLocation(Location location) {
        this.location.set(location);
    }

    public Location getLocation() {
        return location.get();
    }

    public boolean isAvailable(){
        return available.get();
    }

    public String getId() {
        return id;
    }
}