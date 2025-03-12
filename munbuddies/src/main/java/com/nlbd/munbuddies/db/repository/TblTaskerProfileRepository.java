package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblTaskerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblTaskerProfileRepository extends JpaRepository<TblTaskerProfile, Long> {
}
