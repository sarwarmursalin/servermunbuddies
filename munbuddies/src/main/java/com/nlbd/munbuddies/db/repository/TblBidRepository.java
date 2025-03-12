package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblBid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblBidRepository extends JpaRepository<TblBid, Long> {
}
