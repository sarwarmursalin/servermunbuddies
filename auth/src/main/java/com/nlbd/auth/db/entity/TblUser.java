package com.nlbd.auth.db.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Table(schema = "auth", name = "tbl_user")
@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@Builder
@AllArgsConstructor
public class TblUser extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name="email", unique = true, columnDefinition = "TEXT", length = 50)
    private String email;
    @Column(columnDefinition = "TEXT", length = 100)
    private String fullName;
    @Column(nullable = false, columnDefinition = "TEXT", length = 20)
    private String nickName;
    @Column(nullable = false, unique = true, columnDefinition = "TEXT", length = 20)
    private String cellphoneNumber;
    @Column(columnDefinition = "TEXT", length = 200)
    private String profilePicture;
    @Column(nullable = false, columnDefinition = "TEXT", length = 50)
    private String password;
    @Column(name = "verification_code", length = 64)
    private String verification_code;
    @Column(nullable = false, columnDefinition = "boolean default false")
    private Boolean enabled;
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinTable(name = "tbl_user_role",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private List<TblRole> role;
}