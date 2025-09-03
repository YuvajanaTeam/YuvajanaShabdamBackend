package com.mgoscm.Portal.controller;

import com.mgoscm.Portal.entity.Magazine;
import com.mgoscm.Portal.common.APIResponse;
import com.mgoscm.Portal.dto.MagazineDto;
import com.mgoscm.Portal.service.MagazineService;
import com.mgoscm.Portal.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/magazine")
@RequiredArgsConstructor
public class MagazineController {

    private final MagazineService magazineService;
    private final JwtUtil jwtUtil;

    @PostMapping
    ResponseEntity<Void> uploadMagazine(@RequestHeader(value = "Authorization", defaultValue = "") String auth
            ,@RequestBody MagazineDto magazineDto) throws AccessDeniedException {
        //jwtUtil.verify(auth);
        magazineService.uploadMagazine(magazineDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    ResponseEntity<List<Magazine>> getMagazine(@RequestHeader(value = "Authorization", defaultValue = "") String auth) throws AccessDeniedException {
        //jwtUtil.verify(auth);
        List<Magazine> magazineList = magazineService.getMagazine();
        return ResponseEntity.ok(magazineList);
    }

    @GetMapping("/title")
    ResponseEntity<Map<Long, String>> getMagazineTitles(@RequestHeader(value = "Authorization", defaultValue = "") String auth) throws AccessDeniedException {
        //jwtUtil.verify(auth);
        Map<Long, String> magazineList = magazineService.getMagazineTitles();
        return ResponseEntity.ok(magazineList);
    }

    @DeleteMapping
    ResponseEntity<APIResponse> deleteMagazine(@RequestHeader(value = "Authorization", defaultValue = "") String auth, Long magazineId) throws AccessDeniedException {
        jwtUtil.verify(auth);
        magazineService.deleteMagazine(magazineId);
        APIResponse apiResponse = APIResponse.builder()
                .status(200)
                .data("Magazine deleted")
                .build();
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }
}
