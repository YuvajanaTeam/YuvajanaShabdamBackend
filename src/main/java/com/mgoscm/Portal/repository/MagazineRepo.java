package com.mgoscm.Portal.repository;

import com.mgoscm.Portal.entity.Magazine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MagazineRepo extends JpaRepository<Magazine, Long> {
}
