package com.alexber.eventnotificator.service;

import com.alexber.eventnotificator.entity.user.User;
import com.alexber.eventnotificator.entity.user.UserEntity;
import com.alexber.eventnotificator.repository.UserRepository;
import com.alexber.eventnotificator.util.UserEntityConverter;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserEntityConverter userEntityConverter;

    public UserService(UserRepository userRepository, UserEntityConverter userEntityConverter) {
        this.userRepository = userRepository;
        this.userEntityConverter = userEntityConverter;
    }

    public User getUserByLogin(String login) {
        UserEntity foundUserENtity = userRepository.findByLogin(login).orElseThrow(() -> new EntityNotFoundException("User with login " + login + " not found"));
        return userEntityConverter.toUser(foundUserENtity);
    }
}
