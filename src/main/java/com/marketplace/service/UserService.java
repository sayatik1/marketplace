package com.marketplace.service;

import com.marketplace.dto.UserDto;
import com.marketplace.dto.UserPassword;
import com.marketplace.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService extends UserDetailsService{

    Boolean register(UserDto u);
    Boolean updatePassword(UserPassword u);


    void becomeSeller(User currentUser);
    UserDto addUser(UserDto userDto);
    UserDto getUser(Long id);
    List<UserDto> getUsers();
    UserDto updateUser(Long id, UserDto userDto);
    void deleteUser(Long id);
}
