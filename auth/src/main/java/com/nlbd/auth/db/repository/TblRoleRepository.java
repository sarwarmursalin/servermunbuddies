package com.nlbd.auth.db.repository;

import com.nlbd.auth.db.entity.TblRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblRoleRepository extends JpaRepository<TblRole, Long> {
}
