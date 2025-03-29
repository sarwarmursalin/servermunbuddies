package com.nlbd.communication.db.repository;

import com.nlbd.communication.db.entity.TblMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TblMessageRepository extends JpaRepository<TblMessage, Long> {
    @Query("SELECT ms FROM TblMessage ms " +
            "WHERE receiverId = :userId " +
            "order by messageTime DESC"
    )
    List<TblMessage> getMessageWhereUserIsReceiver(@Param("userId") long userId);

    @Query("SELECT ms FROM TblMessage ms " +
            "WHERE receiverId = :userId " +
            "and serviceRequestId = :serviceRequestId " +
            "order by messageTime DESC"
    )
    List<TblMessage> getMessageWhereUserIsReceiverAndForServiceRequest(@Param("userId") long userId,
                                                                       @Param("serviceRequestId") long serviceRequestId);

    @Query("SELECT ms FROM TblMessage ms " +
            "WHERE serviceRequestId = :serviceRequestId " +
            "order by messageTime ASC"
    )
    List<TblMessage> getMessageOfServiceRequest(@Param("serviceRequestId") long serviceRequestId);
}
