// File: TblTaskerReviewStatusRepository.java
package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblTaskerReviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblTaskerReviewStatusRepository extends JpaRepository<TblTaskerReviewStatus, Long> {
    TblTaskerReviewStatus findByServiceRequestId(Long serviceRequestId);
}