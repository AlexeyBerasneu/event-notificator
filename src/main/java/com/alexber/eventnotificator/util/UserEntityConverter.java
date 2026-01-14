package com.alexber.eventnotificator.util;

import com.alexber.eventnotificator.entity.user.User;
import com.alexber.eventnotificator.entity.user.UserDto;
import com.alexber.eventnotificator.entity.user.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserEntityConverter {

    public UserEntity toEntity(User user, String encodedPassword) {
        return new UserEntity(
                user.id(),
                user.login(),
                encodedPassword,
                user.age(),
                user.role()
        );
    }

    public User toUser(UserEntity userEntity) {
        return new User(
                userEntity.getId(),
                userEntity.getLogin(),
                userEntity.getPassword(),
                userEntity.getAge(),
                userEntity.getRole()
        );
    }

    public UserDto toUserDto(UserEntity userEntity) {
        return new UserDto(
                userEntity.getId(),
                userEntity.getLogin(),
                userEntity.getAge(),
                userEntity.getRole()
        );
    }
}
