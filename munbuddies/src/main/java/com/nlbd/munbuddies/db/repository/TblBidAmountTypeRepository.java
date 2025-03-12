package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblBidAmountType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblBidAmountTypeRepository extends JpaRepository<TblBidAmountType, Long> {
}
