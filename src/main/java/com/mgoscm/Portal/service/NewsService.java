package com.mgoscm.Portal.service;

import com.mgoscm.Portal.entity.News;
import com.mgoscm.Portal.dto.NewsDto;

import java.util.List;

public interface NewsService {
    void uploadNews(NewsDto newsDto);
    List<News> getNews();
    void deleteNews(Long newsId);
}
