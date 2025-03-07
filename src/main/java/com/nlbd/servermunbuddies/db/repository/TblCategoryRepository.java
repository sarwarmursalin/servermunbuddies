package com.nlbd.servermunbuddies.db.repository;

import com.nlbd.servermunbuddies.db.entity.TblCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TblCategoryRepository extends JpaRepository<TblCategory, Long> {
}
