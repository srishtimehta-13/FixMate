
package edu.sst.homerepairservicehub.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import edu.sst.homerepairservicehub.dto.CreateRepairRequestRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestResponse;
import edu.sst.homerepairservicehub.dto.UpdateRepairRequestRequest;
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

    public RepairRequestResponse createRequest(
            CreateRepairRequestRequest request) {

        CustomerProfile customer = findCustomerById(request.getCustomerId());

        RepairRequest repairRequest = new RepairRequest();
        repairRequest.setTitle(request.getTitle());
        repairRequest.setProblem(request.getProblem());
        repairRequest.setCategoryTags(request.getCategoryTags());
        repairRequest.setCustomer(customer);

        return convertToResponse(
                repairRequestRepository.save(repairRequest));
    }

    public List<RepairRequestResponse> getAllRequests() {
        return repairRequestRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public RepairRequestResponse getRequestById(Long id) {
        return convertToResponse(findRequestById(id));
    }

    public RepairRequestResponse updateRequest(
            Long id,
            UpdateRepairRequestRequest request) {

        RepairRequest repairRequest = findRequestById(id);

        CustomerProfile customer = findCustomerById(request.getCustomerId());

        repairRequest.setTitle(request.getTitle());
        repairRequest.setProblem(request.getProblem());
        repairRequest.setCategoryTags(request.getCategoryTags());
        repairRequest.setCustomer(customer);

        return convertToResponse(
                repairRequestRepository.save(repairRequest));
    }

    public List<RepairRequestResponse> getRequestsByCustomerId(
            Long customerId) {

        findCustomerById(customerId);

        return repairRequestRepository.findByCustomerId(customerId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public void deleteRequest(Long id) {
        RepairRequest repairRequest = findRequestById(id);
        repairRequestRepository.delete(repairRequest);
    }

    private RepairRequest findRequestById(Long id) {
        return repairRequestRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Repair request not found with ID: " + id));
    }

    private CustomerProfile findCustomerById(Long customerId) {
        return customerProfileRepository.findById(customerId)
                .orElseThrow(() -> new NoSuchElementException(
                        "Customer profile not found with ID: " + customerId));
    }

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
