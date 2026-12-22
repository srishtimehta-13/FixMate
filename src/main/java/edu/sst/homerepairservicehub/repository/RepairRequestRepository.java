
package edu.sst.homerepairservicehub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sst.homerepairservicehub.entity.RepairRequest;

public interface RepairRequestRepository
        extends JpaRepository<RepairRequest, Long> {

    List<RepairRequest> findByCustomerId(Long customerId);
}
