package com.nlbd.munbuddies.db.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Hibernate;

import java.util.List;
import java.util.Objects;

@Table(name = "tbl_service_request_details")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class TblServiceRequestDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="details", columnDefinition = "TEXT", length = 2000)
    private String details;

    @Column(name="image_list", columnDefinition = "TEXT", length = 2000)
    private String imageList;

    @Column(name="video_list", columnDefinition = "TEXT", length = 2000)
    private String videoList;

    private Float taskerRating;

    @Column(name="completion_comment_for_tasker", columnDefinition = "TEXT", length = 2000)
    private String completionCommentForTasker;

    private Float serviceTakerRating;

    @Column(name="completion_comment_for_service_taker", columnDefinition = "TEXT", length = 2000)
    private String completionCommentForServiceTaker;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "fk_tbl_service_details_tbl_service_milestone_id")
    private List<TblServiceMilestone> serviceMilestoneList;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TblServiceRequestDetails that = (TblServiceRequestDetails) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
