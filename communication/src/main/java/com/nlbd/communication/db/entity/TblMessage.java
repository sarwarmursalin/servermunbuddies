package com.nlbd.communication.db.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Hibernate;

import java.time.LocalDateTime;
import java.util.Objects;

@Table(name = "tbl_message")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class TblMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long senderId;

    @Column(name="sender_name", columnDefinition = "TEXT", length = 100)
    private String senderName;

    private Long receiverId;

    @Column(name="receiver_name", columnDefinition = "TEXT", length = 100)
    private String receiverName;

    private Long serviceRequestId;

    @Column(name="service_request_title", columnDefinition = "TEXT", length = 100)
    private String serviceRequestTitle;

    @ManyToOne
    private TblMessageType messageType;

    @Column(name="message", columnDefinition = "TEXT", length = 1000)
    private String message;

    private Boolean isViewed;

    private LocalDateTime messageTime;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TblMessage that = (TblMessage) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
