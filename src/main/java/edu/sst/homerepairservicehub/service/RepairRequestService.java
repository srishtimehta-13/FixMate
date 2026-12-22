
package edu.sst.homerepairservicehub.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import edu.sst.homerepairservicehub.dto.RepairRequestCreateRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestPatchRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestReplaceRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestResponse;
import edu.sst.homerepairservicehub.entity.CustomerProfile;
import edu.sst.homerepairservicehub.entity.RepairRequest;
import edu.sst.homerepairservicehub.repository.CustomerProfileRepository;
import edu.sst.homerepairservicehub.repository.RepairRequestRepository;

@Service
public class RepairRequestService {

    private final RepairRequestRepository repairRequestRepository;
    private final CustomerProfileRepository customerProfileRepository;

    public RepairRequestService(
            RepairRequestRepository repairRequestRepository,
            CustomerProfileRepository customerProfileRepository) {

        this.repairRequestRepository = repairRequestRepository;
        this.customerProfileRepository = customerProfileRepository;
    }

    // Create a new repair request
    public RepairRequestResponse create(
            RepairRequestCreateRequest request) {

        CustomerProfile customer =
                findCustomerById(request.getCustomerId());

        RepairRequest repairRequest = new RepairRequest();
        repairRequest.setTitle(request.getTitle());
        repairRequest.setProblem(request.getProblem());
        repairRequest.setCategoryTags(request.getCategoryTags());
        repairRequest.setCustomer(customer);

        return convertToResponse(
                repairRequestRepository.save(repairRequest));
    }

    // Find all repair requests
    public List<RepairRequestResponse> findAll() {

        return repairRequestRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Find a repair request by ID
    public RepairRequestResponse findById(Long id) {

        return convertToResponse(findRequestById(id));
    }

    // Replace an existing repair request
    public RepairRequestResponse replace(
            Long id,
            RepairRequestReplaceRequest request) {

        RepairRequest repairRequest = findRequestById(id);

        CustomerProfile customer =
                findCustomerById(request.getCustomerId());

        repairRequest.setTitle(request.getTitle());
        repairRequest.setProblem(request.getProblem());
        repairRequest.setCategoryTags(request.getCategoryTags());
        repairRequest.setCustomer(customer);

        return convertToResponse(
                repairRequestRepository.save(repairRequest));
    }

    // Partially update a repair request
    public RepairRequestResponse patch(
            Long id,
            RepairRequestPatchRequest request) {

        RepairRequest repairRequest = findRequestById(id);

        if (request.getTitle() != null) {
            if (request.getTitle().isBlank()) {
                throw new IllegalArgumentException(
                        "Title cannot be blank");
            }
            repairRequest.setTitle(request.getTitle());
        }

        if (request.getProblem() != null) {
            repairRequest.setProblem(request.getProblem());
        }

        if (request.getCategoryTags() != null) {
            repairRequest.setCategoryTags(request.getCategoryTags());
        }

        if (request.getCustomerId() != null) {
            CustomerProfile customer =
                    findCustomerById(request.getCustomerId());

            repairRequest.setCustomer(customer);
        }

        return convertToResponse(
                repairRequestRepository.save(repairRequest));
    }

    // Search repair requests by category tag
    public List<RepairRequestResponse> searchByTag(String tag) {

        if (tag == null || tag.isBlank()) {
            throw new IllegalArgumentException(
                    "Search tag cannot be blank");
        }

        return repairRequestRepository
                .findByCategoryTagIgnoreCase(tag.trim())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Find all repair requests belonging to an owner
    public List<RepairRequestResponse> findByOwnerId(Long ownerId) {

        findCustomerById(ownerId);

        return repairRequestRepository.findByCustomerId(ownerId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Find a repair request or throw 404
    private RepairRequest findRequestById(Long id) {

        return repairRequestRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Repair request not found with ID: " + id));
    }

    // Find a customer or throw 404
    private CustomerProfile findCustomerById(Long customerId) {

        return customerProfileRepository.findById(customerId)
                .orElseThrow(() -> new NoSuchElementException(
                        "Customer profile not found with ID: " + customerId));
    }

    // Convert entity into response DTO
    private RepairRequestResponse convertToResponse(
            RepairRequest repairRequest) {

        return new RepairRequestResponse(
                repairRequest.getId(),
                repairRequest.getTitle(),
                repairRequest.getProblem(),
                repairRequest.getCategoryTags(),
                repairRequest.getCustomer().getId()
        );
    }
}
