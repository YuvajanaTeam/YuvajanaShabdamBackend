package com.mgoscm.Portal.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String userName;
    private String email;
    private String userType;
    private String organization;
    private String mobileNo;
    private String altMobileNo;
    private String password;
    private String country;
    private String state;
    private String city;
}
