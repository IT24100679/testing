package com.landmarkt.seller_panel.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data; 

@Entity
@Table(name = "land_listings") 
@Data 
public class LandListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // SIMULATION: In a real app, this would be set by authentication.
    private Long sellerId = 1L; 

    private BigDecimal price;
    private String size;
    private String address;
    private String landType; 
    private String locationLink; 
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    // Default status for new listings
    private String status = "pending_approval"; 
    
    private LocalDateTime createdAt = LocalDateTime.now();

    public LandListing() {}
    // If you didn't use Lombok, you would manually generate all getters and setters here.
}