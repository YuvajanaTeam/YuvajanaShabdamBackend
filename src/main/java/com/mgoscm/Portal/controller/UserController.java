package com.mgoscm.Portal.controller;

import com.mgoscm.Portal.entity.User;
import com.mgoscm.Portal.common.APIResponse;
import com.mgoscm.Portal.dto.UserCredentials;
import com.mgoscm.Portal.dto.UserDto;
import com.mgoscm.Portal.service.UserService;
import com.mgoscm.Portal.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final JwtUtil jwtUtil;
    
    @PostMapping
    ResponseEntity<Void> addUser(@RequestBody UserDto user){
        userService.addUser(user);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    ResponseEntity<List<User>> getUsers(){
        List<User> userList = userService.getAllUsers();
        return ResponseEntity.ok(userList);
    }

    @PostMapping("/signIn")
    ResponseEntity<APIResponse> signIn(@RequestBody UserCredentials userCredentials){
        APIResponse apiResponse = userService.verifyUser(userCredentials);
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }

    @DeleteMapping
    ResponseEntity<APIResponse> getUser(@RequestHeader(value = "Authorization", defaultValue = "") String auth, Long userId) throws AccessDeniedException {
        jwtUtil.verify(auth);
        userService.deleteUser(userId);
        APIResponse apiResponse = APIResponse.builder()
                .status(200)
                .data("User deleted")
                .build();
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }
}
