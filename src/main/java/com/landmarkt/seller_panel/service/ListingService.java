package com.landmarkt.seller_panel.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.landmarkt.seller_panel.model.LandListing;
import com.landmarkt.seller_panel.repository.ListingRepository;

@Service
public class ListingService {

    private final ListingRepository listingRepository;

    // Spring automatically injects the repository object (Dependency Injection)
    public ListingService(ListingRepository listingRepository) {
        this.listingRepository = listingRepository;
    }

    // 1. Logic for POST (Add New Listing)
    public LandListing createListing(LandListing listing) {
        return listingRepository.save(listing);
    }

    // 2. Logic for GET (My Listings - Filtered Read)
    public List<LandListing> getMyListings() {
        Long currentSellerId = 1L; // SIMULATION: Replace with authenticated user ID
        return listingRepository.findAllBySellerId(currentSellerId);
    }

    // 3. Logic for DELETE (Remove Listing - Soft Delete)
    public boolean removeListing(Long id) {
        Long currentSellerId = 1L; // Authorization check
        Optional<LandListing> listingOptional = listingRepository.findById(id);

        if (listingOptional.isPresent() && listingOptional.get().getSellerId().equals(currentSellerId)) {
            LandListing listing = listingOptional.get();
            listing.setStatus("removed"); // Soft delete: change status instead of actual deletion
            listingRepository.save(listing);
            return true;
        }
        return false;
    }

    // 4. Logic for PUT (Update Existing Listing)
    public LandListing updateListing(Long id, LandListing updatedDetails) {
        Long currentSellerId = 1L; // Authorization check

        // Find the existing listing by ID
        return listingRepository.findById(id)
            .map(listing -> {
                // Verify the seller owns the listing (Authorization)
                if (!listing.getSellerId().equals(currentSellerId)) {
                    // Return null if the seller does not own this listing
                    return null;
                }
                
                // Apply updates from the request body (assuming we allow all fields to be updated)
                listing.setPrice(updatedDetails.getPrice());
                listing.setSize(updatedDetails.getSize());
                listing.setAddress(updatedDetails.getAddress());
                listing.setLandType(updatedDetails.getLandType());
                listing.setLocationLink(updatedDetails.getLocationLink());
                listing.setDescription(updatedDetails.getDescription());
                
                // Save the updated entity back to the database
                return listingRepository.save(listing);
            })
            .orElse(null); // Return null if the listing ID was not found
    }
    
    // 5. Logic for GET (Single Listing - Required for full CRUD)
    public Optional<LandListing> getListingById(Long id) {
        Long currentSellerId = 1L; // Authorization check
        
        Optional<LandListing> listingOptional = listingRepository.findById(id);

        // Only return the listing if it exists AND belongs to the current seller
        if (listingOptional.isPresent() && listingOptional.get().getSellerId().equals(currentSellerId)) {
            return listingOptional;
        }
        return Optional.empty();
    }
}