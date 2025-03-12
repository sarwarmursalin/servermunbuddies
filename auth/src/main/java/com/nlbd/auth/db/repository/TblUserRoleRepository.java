package com.nlbd.auth.db.repository;

import com.nlbd.auth.db.entity.TblUserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblUserRoleRepository extends JpaRepository<TblUserRole, Long> {
}
