package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblTaskProgressState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TblTaskProgressStateRepository extends JpaRepository<TblTaskProgressState, Long> {

    @Query("SELECT tps FROM TblTaskProgressState tps ORDER BY tps.stateOrder ASC")
    List<TblTaskProgressState> findAllOrderByStateOrder();

    TblTaskProgressState findByStateName(String stateName);

    @Query("SELECT tps FROM TblTaskProgressState tps WHERE tps.stateOrder > :currentOrder ORDER BY tps.stateOrder ASC")
    List<TblTaskProgressState> findNextStates(Integer currentOrder);

    @Query("SELECT tps FROM TblTaskProgressState tps WHERE tps.stateOrder = :stateOrder")
    TblTaskProgressState findByStateOrder(Integer stateOrder);
}