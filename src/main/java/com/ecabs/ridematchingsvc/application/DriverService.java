package com.ecabs.ridematchingsvc.application;

import com.ecabs.ridematchingsvc.domain.model.Driver;
import com.ecabs.ridematchingsvc.domain.model.Location;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface DriverService {
    void registerOrUpdateDriver(String id, Location location, boolean available);
    List<Driver> getNearestDrivers(Location location, int limit);
    Collection<Driver> getAllDrivers();
}
