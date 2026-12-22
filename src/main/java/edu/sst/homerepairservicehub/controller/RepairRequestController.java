
package edu.sst.homerepairservicehub.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.sst.homerepairservicehub.dto.RepairRequestCreateRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestPatchRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestReplaceRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestResponse;
import edu.sst.homerepairservicehub.service.RepairRequestService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/listings")
public class RepairRequestController {

    private final RepairRequestService repairRequestService;

    public RepairRequestController(RepairRequestService repairRequestService) {
        this.repairRequestService = repairRequestService;
    }

    // Create a repair request
    @PostMapping
    public ResponseEntity<RepairRequestResponse> create(
            @Valid @RequestBody RepairRequestCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(repairRequestService.create(request));
    }

    // Retrieve all repair requests
    @GetMapping
    public ResponseEntity<List<RepairRequestResponse>> findAll() {
        return ResponseEntity.ok(repairRequestService.findAll());
    }

    // Retrieve a repair request by ID
    @GetMapping("/{id}")
    public ResponseEntity<RepairRequestResponse> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(repairRequestService.findById(id));
    }

    // Replace a repair request completely
    @PutMapping("/{id}")
    public ResponseEntity<RepairRequestResponse> replace(
            @PathVariable Long id,
            @Valid @RequestBody RepairRequestReplaceRequest request) {

        return ResponseEntity.ok(repairRequestService.replace(id, request));
    }

    // Partially update a repair request
    @PatchMapping("/{id}")
    public ResponseEntity<RepairRequestResponse> patch(
            @PathVariable Long id,
            @Valid @RequestBody RepairRequestPatchRequest request) {

        return ResponseEntity.ok(repairRequestService.patch(id, request));
    }

    // Search repair requests by category tag
    @GetMapping("/search")
    public ResponseEntity<List<RepairRequestResponse>> searchByTag(
            @RequestParam String tag) {

        return ResponseEntity.ok(repairRequestService.searchByTag(tag));
    }

    // Retrieve repair requests belonging to a customer
    @GetMapping("/by-owner/{ownerId}")
    public ResponseEntity<List<RepairRequestResponse>> findByOwnerId(
            @PathVariable Long ownerId) {

        return ResponseEntity.ok(
                repairRequestService.findByOwnerId(ownerId));
    }

    // Handle missing repair requests or customers
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleNotFound(
            NoSuchElementException exception) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    // Handle invalid input values
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleBadRequest(
            IllegalArgumentException exception) {

        return ResponseEntity.badRequest()
                .body(exception.getMessage());
    }

    // Handle validation errors from request DTOs
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst()
                .orElse("Invalid request");

        return ResponseEntity.badRequest().body(message);
    }
}
