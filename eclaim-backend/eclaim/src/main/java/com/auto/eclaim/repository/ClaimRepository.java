package com.auto.eclaim.repository;

import com.auto.eclaim.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

    List<Claim> findByCustomerId(Long customerId);

    List<Claim> findByStatusIn(List<String> statuses);

    List<Claim> findByStatus(String status);

    Optional<Claim> findByIdAndCustomerId(Long id, Long customerId);

}
