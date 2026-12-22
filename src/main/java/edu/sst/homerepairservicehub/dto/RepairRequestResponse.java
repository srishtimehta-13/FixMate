
package edu.sst.homerepairservicehub.dto;

import java.util.Set;

public class RepairRequestResponse {

    private Long id;
    private String title;
    private String problem;
    private Set<String> categoryTags;
    private Long customerId;

    public RepairRequestResponse(
            Long id,
            String title,
            String problem,
            Set<String> categoryTags,
            Long customerId) {

        this.id = id;
        this.title = title;
        this.problem = problem;
        this.categoryTags = categoryTags;
        this.customerId = customerId;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getProblem() {
        return problem;
    }

    public Set<String> getCategoryTags() {
        return categoryTags;
    }

    public Long getCustomerId() {
        return customerId;
    }
}
