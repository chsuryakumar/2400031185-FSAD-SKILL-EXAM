package com.hotel.repository;

import com.hotel.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Hotel entity.
 * Provides CRUD operations for hotels.
 */
@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer> {
    // JpaRepository provides basic CRUD operations:
    // - save(entity) - save or update an entity
    // - findById(id) - find entity by id
    // - findAll() - find all entities
    // - deleteById(id) - delete entity by id
    // - count() - count entities
    
    // Additional custom query methods can be added here if needed
}
