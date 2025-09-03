package com.mgoscm.Portal.repository;

import com.mgoscm.Portal.entity.ContentData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContentRepo extends JpaRepository<ContentData,Long> {

}
