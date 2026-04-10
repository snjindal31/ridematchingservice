package com.ecabs.ridematchingsvc.mapper;

import com.ecabs.ridematchingsvc.domain.model.Driver;
import com.ecabs.ridematchingsvc.dto.response.DriverResponse;

public class DriverMapper {

    public static DriverResponse toResponse(Driver driver) {
        return new DriverResponse(
                driver.getId(),
                driver.getLocation().x(),
                driver.getLocation().y()
        );
    }
}
