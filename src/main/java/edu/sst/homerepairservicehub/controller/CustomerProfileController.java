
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

import edu.sst.homerepairservicehub.dto.CustomerProfileCreateRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfilePatchRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfileReplaceRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfileResponse;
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

    // POST /api/profiles
    @PostMapping
    public ResponseEntity<CustomerProfileResponse> create(
            @Valid @RequestBody CustomerProfileCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customerProfileService.create(request));
    }

    // GET /api/profiles
    @GetMapping
    public ResponseEntity<List<CustomerProfileResponse>> findAll() {

        return ResponseEntity.ok(
                customerProfileService.findAll());
    }

    // GET /api/profiles/{id}
    @GetMapping("/{id}")
    public ResponseEntity<CustomerProfileResponse> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                customerProfileService.findById(id));
    }

    // PUT /api/profiles/{id}
    @PutMapping("/{id}")
    public ResponseEntity<CustomerProfileResponse> replace(
            @PathVariable Long id,
            @Valid @RequestBody CustomerProfileReplaceRequest request) {

        return ResponseEntity.ok(
                customerProfileService.replace(id, request));
    }

    // PATCH /api/profiles/{id}
    @PatchMapping("/{id}")
    public ResponseEntity<CustomerProfileResponse> patch(
            @PathVariable Long id,
            @Valid @RequestBody CustomerProfilePatchRequest request) {

        return ResponseEntity.ok(
                customerProfileService.patch(id, request));
    }

    // GET /api/profiles/search?tag=...
    @GetMapping("/search")
    public ResponseEntity<List<CustomerProfileResponse>> searchByTag(
            @RequestParam String tag) {

        return ResponseEntity.ok(
                customerProfileService.searchByTag(tag));
    }

    // Handle missing profile -> 404
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleNotFound(
            NoSuchElementException exception) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    // Handle duplicate email -> 409
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleConflict(
            IllegalStateException exception) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }

    // Handle invalid input -> 400
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleBadRequest(
            IllegalArgumentException exception) {

        return ResponseEntity.badRequest()
                .body(exception.getMessage());
    }

    // Handle DTO validation errors -> 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": "
                        + error.getDefaultMessage())
                .findFirst()
                .orElse("Invalid request");

        return ResponseEntity.badRequest().body(message);
    }
}
