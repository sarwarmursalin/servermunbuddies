package com.nlbd.servermunbuddies.db.repository;

import com.nlbd.servermunbuddies.db.entity.TblServiceTaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblServiceTakerRepository extends JpaRepository<TblServiceTaker, Long> {
}
