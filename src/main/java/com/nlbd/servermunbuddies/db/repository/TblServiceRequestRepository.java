package com.nlbd.servermunbuddies.db.repository;

import com.nlbd.servermunbuddies.db.entity.TblServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblServiceRequestRepository extends JpaRepository<TblServiceRequest, Long> {
}
