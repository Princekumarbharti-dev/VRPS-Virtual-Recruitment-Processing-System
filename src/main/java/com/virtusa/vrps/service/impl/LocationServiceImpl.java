package com.virtusa.vrps.service.impl;

import com.virtusa.vrps.dao.LocationDAO;
import com.virtusa.vrps.entity.Location;
import com.virtusa.vrps.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LocationServiceImpl implements LocationService {

    @Autowired
    private LocationDAO locationDAO;

    @Override
    public List<Location> getAllLocations() {
        return locationDAO.getAllLocations();
    }

    @Override
    public Location getLocationById(int id) {
        return locationDAO.getLocationById(id);
    }

    @Override
    public void saveLocation(Location location) {
        locationDAO.saveLocation(location);
    }

    @Override
    public void deleteLocation(int id) {
        locationDAO.deleteLocation(id);
    }
}
