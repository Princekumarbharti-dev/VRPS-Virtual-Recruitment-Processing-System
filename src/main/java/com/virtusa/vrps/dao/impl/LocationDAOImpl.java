package com.virtusa.vrps.dao.impl;

import com.virtusa.vrps.dao.LocationDAO;
import com.virtusa.vrps.entity.Location;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
@Transactional
public class LocationDAOImpl implements LocationDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Location> getAllLocations() {
        return entityManager.createQuery("from Location", Location.class).getResultList();
    }

    @Override
    public Location getLocationById(int id) {
        return entityManager.find(Location.class, id);
    }

    @Override
    public void saveLocation(Location location) {
        if(location.getId() == 0) {
            entityManager.persist(location);
        } else {
            entityManager.merge(location);
        }
    }

    @Override
    public void deleteLocation(int id) {
        Location loc = getLocationById(id);
        if(loc != null) {
            entityManager.remove(loc);
        }
    }
}
