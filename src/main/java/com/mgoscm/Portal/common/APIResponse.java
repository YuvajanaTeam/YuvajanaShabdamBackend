package com.mgoscm.Portal.common;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class APIResponse {
    Integer status;
    Object data;
    Object error;
}
