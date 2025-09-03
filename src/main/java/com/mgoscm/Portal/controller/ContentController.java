package com.mgoscm.Portal.controller;

import com.mgoscm.Portal.dto.ArticleDto;
import com.mgoscm.Portal.entity.ContentData;
import com.mgoscm.Portal.common.APIResponse;
import com.mgoscm.Portal.service.ContentService;
import com.mgoscm.Portal.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/content")
@RequiredArgsConstructor
public class ContentController {
    private final ContentService contentService;
    private final JwtUtil jwtUtil;

    @PostMapping
    ResponseEntity<Void> uploadData(@RequestHeader(value = "Authorization", defaultValue = "") String auth
            , @RequestBody ArticleDto articleDto) throws AccessDeniedException {
        contentService.uploadContent(articleDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    ResponseEntity<List<ContentData>> getData(@RequestHeader(value = "Authorization", defaultValue = "") String auth)
            throws AccessDeniedException {
        //jwtUtil.verify(auth);
        List<ContentData> contentDataList = contentService.getContent();
        return ResponseEntity.ok(contentDataList);
    }

    @DeleteMapping
    ResponseEntity<APIResponse> deleteData(@RequestHeader(value = "Authorization", defaultValue = "") String auth, Long contentId) throws AccessDeniedException {
        jwtUtil.verify(auth);
        contentService.deleteContent(contentId);
        APIResponse apiResponse = APIResponse.builder()
                .status(200)
                .data("Content deleted")
                .build();
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }
}
