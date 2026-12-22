
package edu.sst.homerepairservicehub.dto;

import java.util.Set;

import jakarta.validation.constraints.Size;

public class RepairRequestPatchRequest {

    private String title;

    @Size(max = 2000, message = "Problem description is too long")
    private String problem;

    private Set<String> categoryTags;

    private Long customerId;

    public RepairRequestPatchRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getProblem() {
        return problem;
    }

    public void setProblem(String problem) {
        this.problem = problem;
    }

    public Set<String> getCategoryTags() {
        return categoryTags;
    }

    public void setCategoryTags(Set<String> categoryTags) {
        this.categoryTags = categoryTags;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}
