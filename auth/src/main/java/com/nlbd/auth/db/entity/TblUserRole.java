package com.nlbd.auth.db.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(schema = "auth", name = "tbl_user_role")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@Builder
@AllArgsConstructor
public class TblUserRole extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    private TblUser user;

    @OneToOne(fetch = FetchType.EAGER)
    private TblRole role;
}