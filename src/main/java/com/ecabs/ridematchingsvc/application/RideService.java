package com.ecabs.ridematchingsvc.application;

import com.ecabs.ridematchingsvc.domain.model.Location;
import com.ecabs.ridematchingsvc.domain.model.Ride;

import java.util.List;

public interface RideService {
    Ride requestRide(String riderId, Location pickup);
    void completeRide(String rideId);
    List<Ride> getRidesByRiderId(String riderId);
}
