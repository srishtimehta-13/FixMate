
package edu.sst.homerepairservicehub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import edu.sst.homerepairservicehub.entity.RepairRequest;

public interface RepairRequestRepository
        extends JpaRepository<RepairRequest, Long> {

    // Find repair requests belonging to a customer
    List<RepairRequest> findByCustomerId(Long customerId);

    // Search by category tag, ignoring case and avoiding duplicates
    @Query("""
        SELECT DISTINCT r
        FROM RepairRequest r
        JOIN r.categoryTags t
        WHERE LOWER(t) = LOWER(:tag)
        """)
    List<RepairRequest> findByCategoryTagIgnoreCase(
            @Param("tag") String tag);
}
