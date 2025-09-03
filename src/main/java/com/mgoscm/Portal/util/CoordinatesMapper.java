package com.mgoscm.Portal.util;

import com.mgoscm.Portal.dto.CoordinatesDto;
import com.mgoscm.Portal.entity.Coordinates;

public class CoordinatesMapper {

    public static CoordinatesDto toDto(Coordinates entity) {
        if (entity == null) return null;
        CoordinatesDto dto = new CoordinatesDto();
        dto.setTop(entity.getTop());
        dto.setLeft(entity.getLeft());
        dto.setHeight(entity.getHeight());
        dto.setWidth(entity.getWidth());
        return dto;
    }

    public static Coordinates toEntity(CoordinatesDto dto) {
        if (dto == null) return null;
        return new Coordinates(dto.getTop(), dto.getLeft(), dto.getHeight(), dto.getWidth());
    }
}

