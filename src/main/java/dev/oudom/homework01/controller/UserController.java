package dev.oudom.homework01.controller;

import dev.oudom.homework01.dto.CreateUserRequest;
import dev.oudom.homework01.dto.FilterDto;
import dev.oudom.homework01.dto.UpdateUserRequest;
import dev.oudom.homework01.dto.UserResponse;
import dev.oudom.homework01.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/filter")
    public Page<UserResponse> filterUsers(
            @RequestBody FilterDto filter,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "25") int size
            ) {
        return userService.filterUsers(filter, page, size);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserResponse createNewUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        return userService.createNew(createUserRequest);
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable String id) {
        return userService.findById(id);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable String id) {
        userService.deleteById(id);
    }

    @PatchMapping("/{id}")
    public UserResponse updateUserById(
            @PathVariable String id,
            @Valid @RequestBody UpdateUserRequest updateUserRequest
    ) {
        return userService.updateById(id, updateUserRequest);
    }
}
