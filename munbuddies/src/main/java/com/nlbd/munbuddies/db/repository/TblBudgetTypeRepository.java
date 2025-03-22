package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblBudgetType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblBudgetTypeRepository extends JpaRepository<TblBudgetType, Long> {
}
