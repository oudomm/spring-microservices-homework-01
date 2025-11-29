package dev.oudom.homework01.mapper;

import dev.oudom.homework01.domain.User;
import dev.oudom.homework01.dto.CreateUserRequest;
import dev.oudom.homework01.dto.UpdateUserRequest;
import dev.oudom.homework01.dto.UserResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toUser(CreateUserRequest createUserRequest);

    UserResponse fromUser(User user);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUserPartially(UpdateUserRequest updateUserRequest, @MappingTarget User user);
}
