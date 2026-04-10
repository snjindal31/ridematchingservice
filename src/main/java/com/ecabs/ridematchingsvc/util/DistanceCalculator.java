
package com.ecabs.ridematchingsvc.util;

import com.ecabs.ridematchingsvc.domain.model.Location;

public class DistanceCalculator {

    public static double distance(Location a, Location b) {
        return Math.hypot(a.x() - b.x(), a.y() - b.y());
    }
}