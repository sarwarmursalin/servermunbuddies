package com.nlbd.servermunbuddies.db.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Hibernate;

import java.util.Objects;

@Table(name = "tbl_tasker_profile")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class TblTaskerProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="capability", columnDefinition = "TEXT", length = 2000)
    private String capability;

    @Column(name="image_list", columnDefinition = "TEXT", length = 2000)
    private String imageList;

    @Column(name="video_list", columnDefinition = "TEXT", length = 2000)
    private String videoList;

    @ManyToOne
    private TblCategory serviceCategoryForTasker;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TblTaskerProfile that = (TblTaskerProfile) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
