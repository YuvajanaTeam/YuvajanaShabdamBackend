package com.mgoscm.Portal.dto;

import lombok.Data;

@Data
public class UserDto {
    String userName;
    String email;
    String userType;
    String organization;
    String mobileNo;
    String altMobileNo;
    String password;
    String country;
    String state;
    String city;
}
