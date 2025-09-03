package com.mgoscm.Portal.service;

import com.mgoscm.Portal.entity.Magazine;
import com.mgoscm.Portal.dto.MagazineDto;
import com.mgoscm.Portal.enums.Status;
import com.mgoscm.Portal.repository.MagazineRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MagazineServiceImpl implements MagazineService {
    private final MagazineRepo magazineRepo;

    @Override
    public void uploadMagazine(MagazineDto magazineDto) {
        Magazine magazine = Magazine.builder()
                .title(magazineDto.getTitle())
                .issueNumber(magazineDto.getIssueNumber())
                .coverImage(Base64.getDecoder().decode(magazineDto.getCoverImage()))
                .createdAt(Instant.now().toEpochMilli())
                .updatedAt(Instant.now().toEpochMilli())
                .status(Status.PUBLISHED)
                .build();
        magazineRepo.save(magazine);
    }

    @Override
    public List<Magazine> getMagazine() {
        return magazineRepo.findAll();
    }

    @Override
    public void deleteMagazine(Long magazineId) {
        magazineRepo.deleteById(magazineId);
    }

    @Override
    public Map<Long, String> getMagazineTitles() {
       List<Magazine> magazines =  magazineRepo.findAll();
        return magazines.stream().collect(Collectors.toMap(Magazine::getId, Magazine::getTitle));
    }
}
