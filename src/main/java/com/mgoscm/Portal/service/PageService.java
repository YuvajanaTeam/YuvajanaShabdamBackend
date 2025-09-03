package com.mgoscm.Portal.service;

import com.mgoscm.Portal.dto.PageDto;
import com.mgoscm.Portal.dto.PageResponseDto;

import java.util.List;

public interface PageService {
    void uploadPage(PageDto pageDto);
    List<PageResponseDto> getPage(Long magazineId);
    void deletePage(Long pageId);
}
