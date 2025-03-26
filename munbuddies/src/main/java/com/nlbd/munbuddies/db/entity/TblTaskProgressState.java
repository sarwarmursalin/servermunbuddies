package com.nlbd.munbuddies.db.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Hibernate;

import java.util.Objects;

@Table(name = "tbl_task_progress_state")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class TblTaskProgressState {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="state_name", columnDefinition = "TEXT", length = 100)
    private String stateName;

    @Column(name="description", columnDefinition = "TEXT", length = 500)
    private String description;

    @Column(name="state_order")
    private Integer stateOrder;

    @Column(name="updatable_by_tasker")
    private Boolean updatableByTasker;

    @Column(name="updatable_by_service_taker")
    private Boolean updatableByServiceTaker;

    @Column(name="is_final_state")
    private Boolean isFinalState;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TblTaskProgressState that = (TblTaskProgressState) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}