package dev.oudom.homework01.service.impl;

import dev.oudom.homework01.domain.User;
import dev.oudom.homework01.dto.CreateUserRequest;
import dev.oudom.homework01.dto.FilterDto;
import dev.oudom.homework01.dto.UpdateUserRequest;
import dev.oudom.homework01.dto.UserResponse;
import dev.oudom.homework01.filter.FilteringFactory;
import dev.oudom.homework01.mapper.UserMapper;
import dev.oudom.homework01.repository.UserRepository;
import dev.oudom.homework01.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> filterUsers(FilterDto filter, int page, int size) {

        Sort sortByName = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sortByName);

        Page<User> filteredUsers = userRepository.findAllWithFilter(
                User.class,
                FilteringFactory.parseFromParams(filter.filter(), User.class),
                pageable);

        return filteredUsers.map(userMapper::fromUser);
    }

    @Override
    public UserResponse createNew(CreateUserRequest createUserRequest) {

        if (userRepository.existsByUsername(createUserRequest.username())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists"
            );
        }

        if (userRepository.existsByEmail(createUserRequest.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists"
            );
        }

        if (userRepository.existsByPhoneNumber(createUserRequest.phoneNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Phone number already exists"
            );
        }

        User user = userMapper.toUser(createUserRequest);

        userRepository.save(user);

        return userMapper.fromUser(user);
    }

    @Override
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::fromUser)
                .toList();
    }

    @Override
    public UserResponse findById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found")
                );
        return userMapper.fromUser(user);
    }

    @Override
    public UserResponse updateById(String id, UpdateUserRequest updateUserRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found")
                );
        userMapper.toUserPartially(updateUserRequest, user);
        userRepository.save(user);
        return userMapper.fromUser(user);
    }

    @Override
    public void deleteById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found")
                );
        userRepository.delete(user);
    }
}
