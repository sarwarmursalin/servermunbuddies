package com.nlbd.auth.db.repository;

import com.nlbd.auth.db.entity.TblUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TblUserRepository extends JpaRepository<TblUser, Long> {
    List<TblUser> findByEmail(String email);
    @Query("SELECT u FROM TblUser u WHERE u.verification_code = ?1")
    TblUser findByVerificationCode(String code);
}
