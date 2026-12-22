
package edu.sst.homerepairservicehub.dto;

import java.util.Set;

public class CustomerProfileResponse {

    private Long id;
    private String name;
    private String email;
    private String description;
    private String serviceArea;
    private Set<String> tags;

    public CustomerProfileResponse() {
    }

    public CustomerProfileResponse(
            Long id,
            String name,
            String email,
            String description,
            String serviceArea,
            Set<String> tags) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.description = description;
        this.serviceArea = serviceArea;
        this.tags = tags;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDescription() {
        return description;
    }

    public String getServiceArea() {
        return serviceArea;
    }

    public Set<String> getTags() {
        return tags;
    }
}
