package com.mgoscm.Portal.service;

import com.mgoscm.Portal.entity.Advertisement;
import com.mgoscm.Portal.entity.ContentData;
import com.mgoscm.Portal.entity.Page;
import com.mgoscm.Portal.dto.AdvertisementDto;
import com.mgoscm.Portal.enums.Category;
import com.mgoscm.Portal.enums.Status;
import com.mgoscm.Portal.repository.AdvertisementRepo;
import com.mgoscm.Portal.repository.PageRepo;
import com.mgoscm.Portal.util.CoordinatesMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdvertisementServiceImpl  implements AdvertisementService{
    private final AdvertisementRepo advertisementRepo;
    private final PageRepo pageRepo;
    @Override
    public void uploadAdvertisement(AdvertisementDto advertisementDto){
        Advertisement advertisement;
        if (advertisementDto.getId() != null) {
            Optional<Advertisement> existing = advertisementRepo.findById(advertisementDto.getId());
            if (existing.isPresent()) {
                advertisement = existing.get();
                // Only update coordinates and other mutable fields
                advertisement.setImageCoordinates(CoordinatesMapper.toEntity(advertisementDto.getImageCoordinates()));
                advertisementRepo.save(advertisement);
                return;
            }
        }

        // If no ID or not found, create new
        Optional<Page> page = pageRepo.findById(advertisementDto.getPageId());
        if (page.isPresent()) {
            advertisement = Advertisement.builder()
                    .title(advertisementDto.getTitle())
                    .description(advertisementDto.getDescription())
                    .image(Base64.getDecoder().decode(advertisementDto.getImage()))
                    .imageCoordinates(CoordinatesMapper.toEntity(advertisementDto.getImageCoordinates()))
                    .page(page.get())
                    .startDate(advertisementDto.getStartDate())
                    .endDate(advertisementDto.getEndDate())
                    .status(Status.PUBLISHED)
                    .build();
            advertisementRepo.save(advertisement);
        }
    }

    @Override
    public List<Advertisement> getAdvertisement(){
        return advertisementRepo.findAll();
    }

    @Override
    public void deleteAdvertisement(Long advertisementId){
        advertisementRepo.deleteById(advertisementId);
    }
}
