package dev.oudom.homework01.service;

import dev.oudom.homework01.dto.CreateUserRequest;
import dev.oudom.homework01.dto.FilterDto;
import dev.oudom.homework01.dto.UpdateUserRequest;
import dev.oudom.homework01.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {

    Page<UserResponse> filterUsers(FilterDto filter, int page, int size);

    UserResponse createNew(CreateUserRequest createUserRequest);

    List<UserResponse> findAll();

    UserResponse findById(String id);

    UserResponse updateById(String id, UpdateUserRequest updateUserRequest);

    void deleteById(String id);
}
