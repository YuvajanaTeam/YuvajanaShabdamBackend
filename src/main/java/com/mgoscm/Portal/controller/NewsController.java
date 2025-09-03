package com.mgoscm.Portal.controller;

import com.mgoscm.Portal.entity.News;
import com.mgoscm.Portal.common.APIResponse;
import com.mgoscm.Portal.dto.NewsDto;
import com.mgoscm.Portal.service.NewsService;
import com.mgoscm.Portal.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;
    private final JwtUtil jwtUtil;

    @PostMapping
    ResponseEntity<Void> uploadNews(@RequestHeader(value = "Authorization", defaultValue = "") String auth,
                                    @RequestBody NewsDto newsDto) throws AccessDeniedException {
        newsService.uploadNews(newsDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    ResponseEntity<List<News>> getNews(@RequestHeader(value = "Authorization", defaultValue = "") String auth)
            throws AccessDeniedException {
        //jwtUtil.verify(auth);
        List<News> newsList = newsService.getNews();
        return ResponseEntity.ok(newsList);
    }

    @DeleteMapping
    ResponseEntity<APIResponse> deleteNews(@RequestHeader(value = "Authorization", defaultValue = "") String auth, Long newsId) throws AccessDeniedException {
        jwtUtil.verify(auth);
        newsService.deleteNews(newsId);
        APIResponse apiResponse = APIResponse.builder()
                .status(200)
                .data("News deleted")
                .build();
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }
}
