package com.nlbd.communication.db.repository;

import com.nlbd.communication.db.entity.TblMessageType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblMessageTypeRepository extends JpaRepository<TblMessageType, Long> {
}
