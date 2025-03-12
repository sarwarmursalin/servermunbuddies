package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblServiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblServiceStatusRepository extends JpaRepository<TblServiceStatus, Long> {
}
