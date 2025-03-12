package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblServiceTakerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblServiceTakerProfileRepository extends JpaRepository<TblServiceTakerProfile, Long> {
}
