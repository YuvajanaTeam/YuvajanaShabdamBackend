package com.mgoscm.Portal.repository;

import com.mgoscm.Portal.entity.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PageRepo extends JpaRepository<Page, Long> {
    @Query("from Page where magazineId=?1")
    List<Page> getPageFromMagazineId(Long magazineId);
}
