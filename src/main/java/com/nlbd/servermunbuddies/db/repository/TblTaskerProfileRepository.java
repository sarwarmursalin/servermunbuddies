package com.nlbd.servermunbuddies.db.repository;

import com.nlbd.servermunbuddies.db.entity.TblTaskerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblTaskerProfileRepository extends JpaRepository<TblTaskerProfile, Long> {
}
