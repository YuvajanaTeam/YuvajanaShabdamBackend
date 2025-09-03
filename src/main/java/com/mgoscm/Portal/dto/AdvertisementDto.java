package com.mgoscm.Portal.dto;

import com.mgoscm.Portal.entity.Advertisement;
import com.mgoscm.Portal.util.CoordinatesMapper;
import lombok.Builder;
import lombok.Data;

import java.util.Base64;

@Data
@Builder
public class AdvertisementDto {
    Long id;
    String title;
    String description;
    String image;
    CoordinatesDto imageCoordinates;
    Long pageId;
    Long startDate;
    Long endDate;

    public static AdvertisementDto fromEntity(Advertisement advertisement) {
        return AdvertisementDto.builder()
                .id(advertisement.getId())
                .title(advertisement.getTitle())
                .description(advertisement.getDescription())
                .image(Base64.getEncoder().encodeToString(advertisement.getImage()))
                .imageCoordinates(CoordinatesMapper.toDto(advertisement.getImageCoordinates()))
                .startDate(advertisement.getStartDate())
                .endDate(advertisement.getEndDate())
                .pageId(advertisement.getPage().getId())
                .build();
    }
}
