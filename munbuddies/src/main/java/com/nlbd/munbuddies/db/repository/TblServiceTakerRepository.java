package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblServiceTaker;
import com.nlbd.munbuddies.db.entity.TblTasker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TblServiceTakerRepository extends JpaRepository<TblServiceTaker, Long> {
    @Query("SELECT s FROM TblServiceTaker s WHERE s.userId = :userId ")
    TblServiceTaker findByUserId(@Param("userId") Long userId);
}
