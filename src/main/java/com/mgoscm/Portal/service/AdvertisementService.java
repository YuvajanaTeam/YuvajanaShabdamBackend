package com.mgoscm.Portal.service;

import com.mgoscm.Portal.entity.Advertisement;
import com.mgoscm.Portal.dto.AdvertisementDto;

import java.util.List;

public interface AdvertisementService {
    void uploadAdvertisement(AdvertisementDto advertisementDto);
    List<Advertisement> getAdvertisement();
    void deleteAdvertisement(Long advertisementId);
}
