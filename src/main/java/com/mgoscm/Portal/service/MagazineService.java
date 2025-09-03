package com.mgoscm.Portal.service;

import com.mgoscm.Portal.entity.Magazine;
import com.mgoscm.Portal.dto.MagazineDto;

import java.util.List;
import java.util.Map;

public interface MagazineService {
    void uploadMagazine(MagazineDto magazineDto);
    List<Magazine> getMagazine();
    void deleteMagazine(Long magazineId);
    Map<Long, String> getMagazineTitles();
}
