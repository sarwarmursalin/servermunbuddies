package com.nlbd.munbuddies.db.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Hibernate;

import java.util.Objects;

@Table(name = "tbl_service_taker_profile")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class TblServiceTakerProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="image_list", columnDefinition = "TEXT", length = 2000)
    private String imageList;

    @Column(name="video_list", columnDefinition = "TEXT", length = 2000)
    private String videoList;

    @Column(name="address", columnDefinition = "TEXT", length = 1000)
    private String address;

    @Column(name="avatar", columnDefinition = "TEXT", length = 200)
    private String avatar;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TblServiceTakerProfile that = (TblServiceTakerProfile) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
