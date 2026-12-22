
package edu.sst.homerepairservicehub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import edu.sst.homerepairservicehub.entity.RepairRequest;

public interface RepairRequestRepository
        extends JpaRepository<RepairRequest, Long> {

    @Query("""
        SELECT DISTINCT r
        FROM RepairRequest r
        JOIN r.categoryTags t
        WHERE LOWER(t) = LOWER(:tag)
        """)
    List<RepairRequest> findDistinctByTag(
            @Param("tag") String tag);

    @Query("""
        SELECT r
        FROM RepairRequest r
        WHERE r.customer.id = :ownerId
        """)
    List<RepairRequest> findByOwner_Id(
            @Param("ownerId") Long ownerId);
}
