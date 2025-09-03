package com.mgoscm.Portal.controller;

import com.mgoscm.Portal.common.APIResponse;
import com.mgoscm.Portal.dto.PageDto;
import com.mgoscm.Portal.dto.PageResponseDto;
import com.mgoscm.Portal.service.PageService;
import com.mgoscm.Portal.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/page")
@RequiredArgsConstructor
public class PageController {

    private final PageService pageService;
    private final JwtUtil jwtUtil;

    @PostMapping
    ResponseEntity<Void> uploadPage(@RequestHeader(value = "Authorization", defaultValue = "") String auth
            ,@RequestBody PageDto pageDto) throws AccessDeniedException {
        //jwtUtil.verify(auth);
        pageService.uploadPage(pageDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{magazineId}")
    ResponseEntity<List<PageResponseDto>> getPage(@RequestHeader(value = "Authorization", defaultValue = "") String auth
    , @PathVariable Long magazineId) throws AccessDeniedException {
        //jwtUtil.verify(auth);
        List<PageResponseDto> pageList = pageService.getPage(magazineId);
        return ResponseEntity.ok(pageList);
    }

    @DeleteMapping
    ResponseEntity<APIResponse> deletePage(@RequestHeader(value = "Authorization", defaultValue = "") String auth, Long pageId) throws AccessDeniedException {
        jwtUtil.verify(auth);
        pageService.deletePage(pageId);
        APIResponse apiResponse = APIResponse.builder()
                .status(200)
                .data("Page deleted")
                .build();
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }
}
