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
            "WHERE senderId = :userId or receiverId = :userId " +
            "order by messageTime DESC"
    )
    List<TblMessage> getMessageWhereUserIsInvolved(@Param("userId") long userId);

    @Query("SELECT ms FROM TblMessage ms " +
            "WHERE serviceRequestId = :serviceRequestId " +
            "order by messageTime DESC"
    )
    List<TblMessage> getMessageOfServiceRequest(@Param("serviceRequestId") long serviceRequestId);
}
