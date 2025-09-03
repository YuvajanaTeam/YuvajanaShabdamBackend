package com.mgoscm.Portal.service;

import com.mgoscm.Portal.entity.User;
import com.mgoscm.Portal.common.APIResponse;
import com.mgoscm.Portal.dto.UserCredentials;
import com.mgoscm.Portal.dto.UserDto;
import com.mgoscm.Portal.repository.UserRepo;
import com.mgoscm.Portal.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;
    private final JwtUtil jwtUtil;

    @Override
    public void addUser(UserDto userDto) {
        User user = User.builder()
                .userName(userDto.getUserName())
                .email(userDto.getEmail())
                .userType(userDto.getUserType())
                .organization(userDto.getOrganization())
                .mobileNo(userDto.getMobileNo())
                .altMobileNo(userDto.getAltMobileNo())
                .password(userDto.getPassword())
                .country(userDto.getCountry())
                .state(userDto.getState())
                .city(userDto.getCity())
                .build();
        userRepo.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public APIResponse verifyUser(UserCredentials userCredentials) {
        Optional<User> user = userRepo.findUserByUserNameAndPassword(userCredentials.getUserName(),
                userCredentials.getPassword());
        if (user.isEmpty()) {
            return APIResponse.builder()
                    .status(400)
                    .data("Invalid credentials")
                    .build();
        } else {
            String token = jwtUtil.generateJwt(user.get());
            Map<String, Object> data = new HashMap<>();
            data.put("ACCESSTOKEN", token);
            data.put("Role", user.get().getUserName());
            return APIResponse.builder().status(200)
                    .data(data)
                    .build();
        }

    }

    @Override
    public void deleteUser(Long userId){
        userRepo.deleteById(userId);
    }

}
