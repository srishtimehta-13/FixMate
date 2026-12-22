
package edu.sst.homerepairservicehub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sst.homerepairservicehub.entity.CustomerProfile;

public interface CustomerProfileRepository
        extends JpaRepository<CustomerProfile, Long> {

    Optional<CustomerProfile> findByEmail(String email);
}
