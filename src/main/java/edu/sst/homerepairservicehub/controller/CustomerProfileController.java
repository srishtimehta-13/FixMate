
package edu.sst.homerepairservicehub.controller;

import java.util.List;
import java.util.Map;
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

import edu.sst.homerepairservicehub.dto.CreateCustomerProfileRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfileResponse;
import edu.sst.homerepairservicehub.dto.PatchCustomerProfileRequest;
import edu.sst.homerepairservicehub.dto.ReplaceCustomerProfileRequest;
import edu.sst.homerepairservicehub.service.CustomerProfileService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/profiles")
public class CustomerProfileController {

    private final CustomerProfileService customerProfileService;

    public CustomerProfileController(
            CustomerProfileService customerProfileService) {
        this.customerProfileService = customerProfileService;
    }

    // CREATE profile
    @PostMapping
    public ResponseEntity<CustomerProfileResponse> createProfile(
            @Valid @RequestBody CreateCustomerProfileRequest request) {

        CustomerProfileResponse response =
                customerProfileService.createProfile(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET all profiles
    @GetMapping
    public ResponseEntity<List<CustomerProfileResponse>> getAllProfiles() {

        return ResponseEntity.ok(
                customerProfileService.getAllProfiles());
    }

    // GET profile by ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerProfileResponse> getProfileById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                customerProfileService.getProfileById(id));
    }

    // PUT: Replace complete profile
    @PutMapping("/{id}")
    public ResponseEntity<CustomerProfileResponse> replaceProfile(
            @PathVariable Long id,
            @Valid @RequestBody ReplaceCustomerProfileRequest request) {

        return ResponseEntity.ok(
                customerProfileService.replaceProfile(id, request));
    }

    // PATCH: Update selected fields
    @PatchMapping("/{id}")
    public ResponseEntity<CustomerProfileResponse> patchProfile(
            @PathVariable Long id,
            @Valid @RequestBody PatchCustomerProfileRequest request) {

        return ResponseEntity.ok(
                customerProfileService.patchProfile(id, request));
    }

    // SEARCH profiles by complete tag
    @GetMapping("/search")
    public ResponseEntity<List<CustomerProfileResponse>> searchByTag(
            @RequestParam String tag) {

        return ResponseEntity.ok(
                customerProfileService.searchByTag(tag));
    }

    // Handle missing profiles
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(
            NoSuchElementException exception) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", exception.getMessage()));
    }

    // Handle duplicate emails
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> handleConflict(
            IllegalStateException exception) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("error", exception.getMessage()));
    }

    // Handle invalid input
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(
            IllegalArgumentException exception) {

        return ResponseEntity.badRequest()
                .body(Map.of("error", exception.getMessage()));
    }

    // Handle DTO validation failures
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst()
                .orElse("Invalid request");

        return ResponseEntity.badRequest()
                .body(Map.of("error", message));
    }
}
