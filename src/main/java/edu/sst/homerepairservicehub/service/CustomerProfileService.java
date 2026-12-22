
package edu.sst.homerepairservicehub.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import edu.sst.homerepairservicehub.dto.CustomerProfileCreateRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfilePatchRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfileReplaceRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfileResponse;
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
    public CustomerProfileResponse create(
            CustomerProfileCreateRequest request) {

        ensureEmailAvailable(request.getEmail(), null);

        CustomerProfile profile = new CustomerProfile();
        profile.setName(request.getName());
        profile.setEmail(request.getEmail());
        profile.setDescription(request.getDescription());
        profile.setServiceArea(request.getServiceArea());
        profile.setTags(request.getTags());

        return convertToResponse(
                customerProfileRepository.save(profile));
    }

    // Find all customer profiles
    public List<CustomerProfileResponse> findAll() {
        return customerProfileRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Find a customer profile by ID
    public CustomerProfileResponse findById(Long id) {
        return convertToResponse(findProfileById(id));
    }

    // Replace an existing customer profile
    public CustomerProfileResponse replace(
            Long id,
            CustomerProfileReplaceRequest request) {

        CustomerProfile profile = findProfileById(id);

        ensureEmailAvailable(request.getEmail(), id);

        profile.setName(request.getName());
        profile.setEmail(request.getEmail());
        profile.setDescription(request.getDescription());
        profile.setServiceArea(request.getServiceArea());
        profile.setTags(request.getTags());

        return convertToResponse(
                customerProfileRepository.save(profile));
    }

    // Partially update a customer profile
    public CustomerProfileResponse patch(
            Long id,
            CustomerProfilePatchRequest request) {

        CustomerProfile profile = findProfileById(id);

        if (request.getName() != null) {
            if (request.getName().isBlank()) {
                throw new IllegalArgumentException(
                        "Name cannot be blank");
            }
            profile.setName(request.getName());
        }

        if (request.getEmail() != null) {
            if (request.getEmail().isBlank()) {
                throw new IllegalArgumentException(
                        "Email cannot be blank");
            }

            ensureEmailAvailable(request.getEmail(), id);
            profile.setEmail(request.getEmail());
        }

        if (request.getDescription() != null) {
            profile.setDescription(request.getDescription());
        }

        if (request.getServiceArea() != null) {
            if (request.getServiceArea().isBlank()) {
                throw new IllegalArgumentException(
                        "Service area cannot be blank");
            }
            profile.setServiceArea(request.getServiceArea());
        }

        if (request.getTags() != null) {
            profile.setTags(request.getTags());
        }

        return convertToResponse(
                customerProfileRepository.save(profile));
    }

    // Search customer profiles by tag
    public List<CustomerProfileResponse> searchByTag(String tag) {

        if (tag == null || tag.isBlank()) {
            throw new IllegalArgumentException(
                    "Search tag cannot be blank");
        }

        return customerProfileRepository
                .findProfilesByTagIgnoreCase(tag.trim())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Find a profile or throw an exception if it does not exist
    private CustomerProfile findProfileById(Long id) {
        return customerProfileRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Customer profile not found with ID: " + id));
    }

    // Ensure that the email is not already used by another profile
    private void ensureEmailAvailable(
            String email,
            Long currentProfileId) {

        customerProfileRepository.findByEmail(email)
                .ifPresent(existingProfile -> {
                    if (currentProfileId == null
                            || !existingProfile.getId()
                                    .equals(currentProfileId)) {
                        throw new IllegalStateException(
                                "Email already exists");
                    }
                });
    }

    // Convert entity into response DTO
    private CustomerProfileResponse convertToResponse(
            CustomerProfile profile) {

        return new CustomerProfileResponse(
                profile.getId(),
                profile.getName(),
                profile.getEmail(),
                profile.getDescription(),
                profile.getServiceArea(),
                profile.getTags()
        );
    }
}
