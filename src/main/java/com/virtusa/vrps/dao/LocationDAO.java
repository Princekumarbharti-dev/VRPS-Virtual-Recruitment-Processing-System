package com.virtusa.vrps.dao;

import com.virtusa.vrps.entity.Location;
import java.util.List;

public interface LocationDAO {
    List<Location> getAllLocations();
    Location getLocationById(int id);
    void saveLocation(Location location);
    void deleteLocation(int id);
}
