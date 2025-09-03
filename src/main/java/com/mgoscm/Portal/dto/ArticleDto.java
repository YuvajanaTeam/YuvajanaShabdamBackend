package com.mgoscm.Portal.dto;

import com.mgoscm.Portal.entity.ContentData;
import com.mgoscm.Portal.util.CoordinatesMapper;
import lombok.Builder;
import lombok.Data;

import java.util.Base64;

@Data
@Builder
public class ArticleDto {
    Long id;
    String articleTitle;
    String shortDescription;
    String subCategory;
    String content1;
    String content2;
    String content3;
    String image;
    CoordinatesDto titleCoordinates;
    CoordinatesDto content1Coordinates;
    CoordinatesDto content2Coordinates;
    CoordinatesDto content3Coordinates;
    CoordinatesDto imageCoordinates;
    String language;
    String author;
    Long pageId;

    public static ArticleDto fromEntity(ContentData contentData) {
        return ArticleDto.builder()
                .id(contentData.getId())
                .articleTitle(contentData.getArticleTitle())
                .shortDescription(contentData.getShortDescription())
                .subCategory(contentData.getSubCategory())
                .content1(contentData.getContent1())
                .content2(contentData.getContent2())
                .content3(contentData.getContent3())
                .image(Base64.getEncoder().encodeToString(contentData.getImage()))
                .titleCoordinates(CoordinatesMapper.toDto(contentData.getTitleCoordinates()))
                .content1Coordinates(CoordinatesMapper.toDto(contentData.getContent1Coordinates()))
                .content2Coordinates(CoordinatesMapper.toDto(contentData.getContent2Coordinates()))
                .content3Coordinates(CoordinatesMapper.toDto(contentData.getContent3Coordinates()))
                .imageCoordinates(CoordinatesMapper.toDto(contentData.getImageCoordinates()))
                .language(contentData.getLanguage())
                .author(contentData.getUserName())
                .pageId(contentData.getPage().getId())
                .build();
    }
}
