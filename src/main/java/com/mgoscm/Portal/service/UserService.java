package com.mgoscm.Portal.service;

import com.mgoscm.Portal.entity.User;
import com.mgoscm.Portal.common.APIResponse;
import com.mgoscm.Portal.dto.UserCredentials;
import com.mgoscm.Portal.dto.UserDto;

import java.util.List;

public interface UserService {
    void addUser(UserDto user);
    List<User> getAllUsers();
    APIResponse verifyUser(UserCredentials userCredentials);
    void deleteUser(Long userId);
}
