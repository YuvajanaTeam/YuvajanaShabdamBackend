package com.mgoscm.Portal.dto;

import com.mgoscm.Portal.enums.Status;
import lombok.Data;

@Data
public class MagazineDto {
    String title;
    String issueNumber;
    String coverImage;
    Status status;
}
