package com.mgoscm.Portal.dto;

import com.mgoscm.Portal.entity.ContentData;
import com.mgoscm.Portal.util.CoordinatesMapper;
import lombok.Builder;
import lombok.Data;

import java.util.Base64;

@Data
@Builder
public class ContentDto {
    String articleTitle;
    String shortDescription;
    String subCategory;
    String content;
    String image;
    CoordinatesDto titleCoordinates;
    CoordinatesDto contentCoordinates;
    CoordinatesDto imageCoordinates;
    String language;
    String author;
    Long pageId;

//    public static ContentDto fromEntity(ContentData contentData) {
//        return ContentDto.builder()
//                .articleTitle(contentData.getArticleTitle())
//                .shortDescription(contentData.getShortDescription())
//                .subCategory(contentData.getSubCategory())
//                .content(contentData.getContent())
//                .image(Base64.getEncoder().encodeToString(contentData.getImage()))
//                .contentCoordinates(CoordinatesMapper.toDto(contentData.getContentCoordinates()))
//                .imageCoordinates(CoordinatesMapper.toDto(contentData.getImageCoordinates()))
//                .language(contentData.getLanguage())
//                .author(contentData.getUserName())
//                .build();
//    }
}
