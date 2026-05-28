package com.virtusa.vrps.service;

import com.virtusa.vrps.entity.Location;
import java.util.List;

public interface LocationService {
    List<Location> getAllLocations();
    Location getLocationById(int id);
    void saveLocation(Location location);
    void deleteLocation(int id);
}
