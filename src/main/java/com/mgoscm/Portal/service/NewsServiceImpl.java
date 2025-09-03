package com.mgoscm.Portal.service;

import com.mgoscm.Portal.entity.News;
import com.mgoscm.Portal.entity.Page;
import com.mgoscm.Portal.dto.NewsDto;
import com.mgoscm.Portal.enums.Status;
import com.mgoscm.Portal.repository.NewsRepo;
import com.mgoscm.Portal.repository.PageRepo;
import com.mgoscm.Portal.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService{
    private final NewsRepo newsRepo;
    private final UserRepo userRepo;
    private final PageRepo pageRepo;

    @Override
    public void uploadNews(NewsDto newsDto){
        Optional<Page> magazine = pageRepo.findById(newsDto.getPageId());
        if(magazine.isPresent() ) {
            News news = News.builder()
                    .title(newsDto.getTitle())
                    .content(newsDto.getContent())
                    .image(Base64.getDecoder().decode(newsDto.getImage()))
                    .category(newsDto.getCategory())
                    .author(newsDto.getAuthor())
                    .status(Status.PUBLISHED)
                    .publishedDate(Instant.now().toEpochMilli())
                    .page(magazine.get())
                    .build();
            newsRepo.save(news);
        }
    }

    @Override
    public List<News> getNews(){
        return newsRepo.findAll();
    }

    @Override
    public void deleteNews(Long newsId){
        newsRepo.deleteById(newsId);
    }
}
