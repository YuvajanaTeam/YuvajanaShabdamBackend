package com.mgoscm.Portal.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PageResponseDto {
    Long id;
    Integer pageNo;
    Long magazineId;
    List<ArticleDto> articles;
    List<AdvertisementDto> advertisements;
    List<NewsDto> news;
}
