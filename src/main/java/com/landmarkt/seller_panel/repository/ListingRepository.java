package com.landmarkt.seller_panel.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.landmarkt.seller_panel.model.LandListing;

// Note: Assuming LandListing has an ID type of Long
public interface ListingRepository extends JpaRepository<LandListing, Long> {

    /**
     * Finds all LandListing entities where the sellerId matches the given Long.
     * Spring Data JPA automatically implements this method based on the name.
     */
    List<LandListing> findAllBySellerId(Long sellerId);
}