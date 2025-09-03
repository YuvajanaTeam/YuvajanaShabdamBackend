package com.mgoscm.Portal.controller;

import com.mgoscm.Portal.entity.Advertisement;
import com.mgoscm.Portal.common.APIResponse;
import com.mgoscm.Portal.dto.AdvertisementDto;
import com.mgoscm.Portal.service.AdvertisementService;
import com.mgoscm.Portal.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/advertisement")
@RequiredArgsConstructor
public class AdvertisementController {

    private final AdvertisementService advertisementService;
    private final JwtUtil jwtUtil;

    @PostMapping
    ResponseEntity<Void> uploadAdvertisement(@RequestHeader(value = "Authorization", defaultValue = "") String auth
            ,@RequestBody AdvertisementDto advertisementDto) throws AccessDeniedException {
        //jwtUtil.verify(auth);
        advertisementService.uploadAdvertisement(advertisementDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    ResponseEntity<List<Advertisement>> getAdvertisement(@RequestHeader(value = "Authorization", defaultValue = "") String auth) throws AccessDeniedException {
        //jwtUtil.verify(auth);
        List<Advertisement> advertisementList = advertisementService.getAdvertisement();
        return ResponseEntity.ok(advertisementList);
    }

    @DeleteMapping
    ResponseEntity<APIResponse> deleteAdvertisement(@RequestHeader(value = "Authorization", defaultValue = "") String auth, Long advertisementId) throws AccessDeniedException {
        jwtUtil.verify(auth);
        advertisementService.deleteAdvertisement(advertisementId);
        APIResponse apiResponse = APIResponse.builder()
                .status(200)
                .data("Advertisement deleted")
                .build();
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }
}
