package com.mgoscm.Portal.service;

import com.mgoscm.Portal.dto.ArticleDto;
import com.mgoscm.Portal.entity.ContentData;
import com.mgoscm.Portal.dto.ContentDto;

import java.util.List;

public interface ContentService {
    void uploadContent(ArticleDto articleDto);
    List<ContentData> getContent();
    void deleteContent(Long contentId);
}
