package com.mgoscm.Portal.dto;

import com.mgoscm.Portal.entity.Advertisement;
import com.mgoscm.Portal.entity.ContentData;
import com.mgoscm.Portal.entity.News;
import com.mgoscm.Portal.enums.Status;
import jakarta.persistence.Lob;

import java.util.List;

public class MagazineContentDto {
    Long id;
    String title;
    String issueNumber;
    Long publishedDate;
    @Lob
    byte[] coverImage;
    Status status;
    Long createdAt;
    Long updatedAt;
    List<ContentData> contentDataList;
    List<Advertisement> advertisements;
    List<News> news;
}
