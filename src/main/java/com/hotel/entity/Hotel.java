package com.hotel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * Hotel entity class representing the hotel table in the database.
 * Hotel ID must be provided manually and cannot be null.
 */
@Entity
@Table(name = "hotels")
public class Hotel {

    @Id
    @Column(name = "hotel_id")
    @NotNull(message = "Hotel ID cannot be null")
    private Integer hotelId;

    @Column(name = "name", nullable = false)
    @NotBlank(message = "Hotel name cannot be blank")
    private String name;

    @Column(name = "location")
    private String location;

    @Column(name = "description")
    private String description;

    @Column(name = "date")
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private HotelStatus status;

    @Column(name = "rating")
    private Double rating;

    @Column(name = "price_per_night")
    private Double pricePerNight;

    @Column(name = "available_rooms")
    private Integer availableRooms;

    @Column(name = "contact_number")
    private String contactNumber;

    @Column(name = "email")
    private String email;

    // Default constructor
    public Hotel() {
    }

    // Parameterized constructor
    public Hotel(Integer hotelId, String name, String location, String description, 
                 LocalDate date, HotelStatus status, Double rating, Double pricePerNight,
                 Integer availableRooms, String contactNumber, String email) {
        this.hotelId = hotelId;
        this.name = name;
        this.location = location;
        this.description = description;
        this.date = date;
        this.status = status;
        this.rating = rating;
        this.pricePerNight = pricePerNight;
        this.availableRooms = availableRooms;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    // Getters and Setters
    public Integer getHotelId() {
        return hotelId;
    }

    public void setHotelId(Integer hotelId) {
        this.hotelId = hotelId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public HotelStatus getStatus() {
        return status;
    }

    public void setStatus(HotelStatus status) {
        this.status = status;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(Double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public Integer getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(Integer availableRooms) {
        this.availableRooms = availableRooms;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Hotel{" +
                "hotelId=" + hotelId +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", description='" + description + '\'' +
                ", date=" + date +
                ", status=" + status +
                ", rating=" + rating +
                ", pricePerNight=" + pricePerNight +
                ", availableRooms=" + availableRooms +
                ", contactNumber='" + contactNumber + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
