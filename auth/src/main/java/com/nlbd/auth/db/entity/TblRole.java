package com.nlbd.auth.db.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(schema = "auth", name = "tbl_role")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@Builder
@AllArgsConstructor
public class TblRole extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name="name", columnDefinition = "TEXT", length = 50)
    private String name;
}