package com.mgoscm.Portal.dto;

import com.mgoscm.Portal.entity.News;
import lombok.Builder;
import lombok.Data;

import java.util.Base64;

@Data
@Builder
public class NewsDto {
    String title;
    String content;
    String image;
    String category;
    Long pageId;
    String author;

    public static NewsDto fromEntity(News news) {
        return NewsDto.builder()
                .title(news.getTitle())
                .content(news.getContent())
                .image(Base64.getEncoder().encodeToString(news.getImage()))
                .category(news.getCategory())
                .author(news.getAuthor())
                .build();
    }
}
