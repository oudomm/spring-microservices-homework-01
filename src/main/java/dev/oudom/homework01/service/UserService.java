package dev.oudom.homework01.service;

import dev.oudom.homework01.dto.CreateUserRequest;
import dev.oudom.homework01.dto.UpdateUserRequest;
import dev.oudom.homework01.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createNew(CreateUserRequest createUserRequest);

    List<UserResponse> findAll();

    UserResponse findById(String id);

    UserResponse updateById(String id, UpdateUserRequest updateUserRequest);

    void deleteById(String id);
}
