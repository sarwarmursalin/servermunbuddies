package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblServiceRequestProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblServiceRequestProgressRepository extends JpaRepository<TblServiceRequestProgress, Long> {

    TblServiceRequestProgress findByServiceRequestId(Long serviceRequestId);
}