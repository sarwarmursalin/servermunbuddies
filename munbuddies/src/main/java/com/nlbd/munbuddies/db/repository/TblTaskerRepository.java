package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblTasker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TblTaskerRepository extends JpaRepository<TblTasker, Long> {
    @Query("SELECT t FROM TblTasker t WHERE t.userId = :userId ")
    TblTasker findByUserId(@Param("userId") Long userId);
}
