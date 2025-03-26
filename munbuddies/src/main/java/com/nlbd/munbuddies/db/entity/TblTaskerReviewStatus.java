// File: TblTaskerReviewStatus.java
package com.nlbd.munbuddies.db.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Hibernate;

import java.time.LocalDateTime;
import java.util.Objects;

@Table(name = "tbl_tasker_review_status")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class TblTaskerReviewStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "service_request_id")
    private TblServiceRequest serviceRequest;

    private boolean reviewSubmitted;

    private LocalDateTime reviewedAt;

    private float rating;

    @Column(name="review_comment", columnDefinition = "TEXT", length = 1000)
    private String reviewComment;

    @Column(name="reviewed_by_user_id")
    private Long reviewedByUserId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TblTaskerReviewStatus that = (TblTaskerReviewStatus) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}