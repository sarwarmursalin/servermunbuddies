package com.nlbd.servermunbuddies.db.repository;

import com.nlbd.servermunbuddies.db.entity.TblServiceRequestDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblServiceRequestDetailsRepository extends JpaRepository<TblServiceRequestDetails, Long> {
}
