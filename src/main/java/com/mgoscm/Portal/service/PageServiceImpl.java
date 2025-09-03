package com.mgoscm.Portal.service;

import com.mgoscm.Portal.entity.Page;
import com.mgoscm.Portal.dto.*;
import com.mgoscm.Portal.repository.PageRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class PageServiceImpl implements PageService {
    private final PageRepo pageRepo;

    @Override
    public void uploadPage(PageDto pageDto) {
        Page page = Page.builder()
                .pageNo(pageDto.getPageNo())
                .magazineId(pageDto.getMagazineId())
                .build();
        pageRepo.save(page);
    }

    @Override
    @Transactional
    public List<PageResponseDto> getPage(Long magazineId) {
       List<Page> pages = pageRepo.getPageFromMagazineId(magazineId);
        return pages.stream().map(page -> PageResponseDto.builder()
                        .id(page.getId())
                        .pageNo(page.getPageNo())
                        .magazineId(page.getMagazineId())
                        .articles(page.getContentList().stream()
                                .map(ArticleDto::fromEntity)
                                .collect(Collectors.toList()))
                        .advertisements(page.getAdvertisements().stream()
                                .map(AdvertisementDto::fromEntity)
                                .collect(Collectors.toList()))
                        .news(page.getNews().stream()
                                .map(NewsDto::fromEntity)
                                .collect(Collectors.toList()))
                        .build())
                .collect(Collectors.toList());

    }

    @Override
    public void deletePage(Long pageId) {
        pageRepo.deleteById(pageId);
    }

}
