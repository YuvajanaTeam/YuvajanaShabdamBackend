package com.mgoscm.Portal.dto;

import com.mgoscm.Portal.enums.Category;
import lombok.Data;

@Data
public class VideoDto {
    String articleTitle;
    Category category;
    String shortDescription;
    String subCategory;
    String content;
    String language;
    Long magazineId;
}
