package com.nlbd.munbuddies.db.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Hibernate;

import java.util.List;
import java.util.Objects;

@Table(name = "tbl_service_request")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class TblServiceRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="title", columnDefinition = "TEXT", length = 100)
    private String title;

    @Column(name="description", columnDefinition = "TEXT", length = 1000)
    private String description;

    @ManyToOne
    private TblCategory serviceCategory;

    @ManyToOne
    private TblServiceStatus serviceStatus;

    private float budget;

    @ManyToOne
    private TblBudgetType budgetType;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private TblServiceRequestDetails serviceDetails;

    @ManyToOne
    private TblServiceTaker serviceRequestCreator;

    @ManyToOne
    private TblTasker choosenTasker;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "fk_tbl_service_taker_tbl_bid_id")
    private List<TblBid> bidList;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "fk_tbl_service_taker_tbl_tasker_id")
    private List<TblTasker> invitedTaskerList;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TblServiceRequest that = (TblServiceRequest) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
