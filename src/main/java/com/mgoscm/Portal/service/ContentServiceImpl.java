package com.mgoscm.Portal.service;

import com.mgoscm.Portal.dto.ArticleDto;
import com.mgoscm.Portal.entity.ContentData;
import com.mgoscm.Portal.entity.Page;
import com.mgoscm.Portal.enums.Category;
import com.mgoscm.Portal.repository.ContentRepo;
import com.mgoscm.Portal.repository.PageRepo;
import com.mgoscm.Portal.repository.UserRepo;
import com.mgoscm.Portal.util.CoordinatesMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContentServiceImpl implements ContentService {

    private final ContentRepo contentRepo;
    private final UserRepo userRepo;
    private final PageRepo pageRepo;

    public void uploadContent(ArticleDto articleDto) {
        ContentData contentData;

        if (articleDto.getId() != null) {
            Optional<ContentData> existing = contentRepo.findById(articleDto.getId());
            if (existing.isPresent()) {
                contentData = existing.get();
                // Only update coordinates and other mutable fields
                contentData.setTitleCoordinates(CoordinatesMapper.toEntity(articleDto.getTitleCoordinates()));
                contentData.setContent1Coordinates(CoordinatesMapper.toEntity(articleDto.getContent1Coordinates()));
                contentData.setContent2Coordinates(CoordinatesMapper.toEntity(articleDto.getContent2Coordinates()));
                contentData.setContent3Coordinates(CoordinatesMapper.toEntity(articleDto.getContent3Coordinates()));
                contentData.setImageCoordinates(CoordinatesMapper.toEntity(articleDto.getImageCoordinates()));
                contentRepo.save(contentData);
                return;
            }
        }

        // If no ID or not found, create new
        Optional<Page> page = pageRepo.findById(articleDto.getPageId());
        if (page.isPresent()) {
            contentData = ContentData.builder()
                    .userName(articleDto.getAuthor())
                    .articleTitle(articleDto.getArticleTitle())
                    .shortDescription(articleDto.getShortDescription())
                    .category(Category.ARTICLE)
                    .subCategory(articleDto.getSubCategory())
                    .image(Base64.getDecoder().decode(articleDto.getImage()))
                    .titleCoordinates(CoordinatesMapper.toEntity(articleDto.getTitleCoordinates()))
                    .content1Coordinates(CoordinatesMapper.toEntity(articleDto.getContent1Coordinates()))
                    .content2Coordinates(CoordinatesMapper.toEntity(articleDto.getContent2Coordinates()))
                    .content3Coordinates(CoordinatesMapper.toEntity(articleDto.getContent3Coordinates()))
                    .imageCoordinates(CoordinatesMapper.toEntity(articleDto.getImageCoordinates()))
                    .content1(articleDto.getContent1())
                    .content2(articleDto.getContent2())
                    .content3(articleDto.getContent3())
                    .language(articleDto.getLanguage())
                    .publishedDate(Instant.now().toEpochMilli())
                    .page(page.get())
                    .build();
            contentRepo.save(contentData);
        }
    }


    public List<ContentData> getContent() {
        return contentRepo.findAll();
    }

    @Override
    public void deleteContent(Long contentId) {
        contentRepo.deleteById(contentId);
    }
}
