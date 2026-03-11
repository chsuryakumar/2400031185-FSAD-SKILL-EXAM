package com.hotel.service;

import com.hotel.entity.Hotel;
import com.hotel.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Hotel business logic.
 */
@Service
@Transactional
public class HotelService {

    private final HotelRepository hotelRepository;

    @Autowired
    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    /**
     * Create a new hotel.
     * @param hotel the hotel to create
     * @return the created hotel
     */
    public Hotel createHotel(Hotel hotel) {
        if (hotel.getHotelId() == null) {
            throw new IllegalArgumentException("Hotel ID cannot be null");
        }
        if (hotelRepository.existsById(hotel.getHotelId())) {
            throw new IllegalArgumentException("Hotel with ID " + hotel.getHotelId() + " already exists");
        }
        return hotelRepository.save(hotel);
    }

    /**
     * Update an existing hotel.
     * @param hotelId the hotel ID
     * @param hotel the updated hotel data
     * @return the updated hotel
     */
    public Hotel updateHotel(Integer hotelId, Hotel hotel) {
        Optional<Hotel> existingHotel = hotelRepository.findById(hotelId);
        if (existingHotel.isEmpty()) {
            throw new IllegalArgumentException("Hotel with ID " + hotelId + " not found");
        }
        
        Hotel hotelToUpdate = existingHotel.get();
        
        // Update fields if provided
        if (hotel.getName() != null) {
            hotelToUpdate.setName(hotel.getName());
        }
        if (hotel.getLocation() != null) {
            hotelToUpdate.setLocation(hotel.getLocation());
        }
        if (hotel.getDescription() != null) {
            hotelToUpdate.setDescription(hotel.getDescription());
        }
        if (hotel.getDate() != null) {
            hotelToUpdate.setDate(hotel.getDate());
        }
        if (hotel.getStatus() != null) {
            hotelToUpdate.setStatus(hotel.getStatus());
        }
        if (hotel.getRating() != null) {
            hotelToUpdate.setRating(hotel.getRating());
        }
        if (hotel.getPricePerNight() != null) {
            hotelToUpdate.setPricePerNight(hotel.getPricePerNight());
        }
        if (hotel.getAvailableRooms() != null) {
            hotelToUpdate.setAvailableRooms(hotel.getAvailableRooms());
        }
        if (hotel.getContactNumber() != null) {
            hotelToUpdate.setContactNumber(hotel.getContactNumber());
        }
        if (hotel.getEmail() != null) {
            hotelToUpdate.setEmail(hotel.getEmail());
        }
        
        return hotelRepository.save(hotelToUpdate);
    }

    /**
     * Get all hotels.
     * @return list of all hotels
     */
    @Transactional(readOnly = true)
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    /**
     * Get a hotel by ID.
     * @param hotelId the hotel ID
     * @return optional containing the hotel if found
     */
    @Transactional(readOnly = true)
    public Optional<Hotel> getHotelById(Integer hotelId) {
        return hotelRepository.findById(hotelId);
    }

    /**
     * Delete a hotel by ID.
     * @param hotelId the hotel ID
     */
    public void deleteHotel(Integer hotelId) {
        if (!hotelRepository.existsById(hotelId)) {
            throw new IllegalArgumentException("Hotel with ID " + hotelId + " not found");
        }
        hotelRepository.deleteById(hotelId);
    }
}
