
package edu.sst.homerepairservicehub.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import edu.sst.homerepairservicehub.entity.CustomerProfile;
import edu.sst.homerepairservicehub.repository.CustomerProfileRepository;

@Service
public class CustomerProfileService {

    private final CustomerProfileRepository customerProfileRepository;

    public CustomerProfileService(
            CustomerProfileRepository customerProfileRepository) {
        this.customerProfileRepository = customerProfileRepository;
    }

    // Create a new customer profile
    public CustomerProfile createProfile(CustomerProfile profile) {

        if (customerProfileRepository.findByEmail(profile.getEmail()).isPresent()) {
            throw new IllegalStateException("Email already exists");
        }

        return customerProfileRepository.save(profile);
    }

    // Retrieve all customer profiles
    public List<CustomerProfile> getAllProfiles() {
        return customerProfileRepository.findAll();
    }

    // Retrieve a customer profile by ID
    public CustomerProfile getProfileById(Long id) {
        return customerProfileRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Customer profile not found with ID: " + id
                        ));
    }

    // Delete a customer profile
    public void deleteProfile(Long id) {
        CustomerProfile profile = getProfileById(id);
        customerProfileRepository.delete(profile);
    }
}
