package com.marketplace.controller;

import com.marketplace.dto.UserDto;
import com.marketplace.dto.UserPassword;
import com.marketplace.entity.User;
import com.marketplace.service.UserService;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/user")
public class UserRestController {


    private final UserService userService;

    public UserRestController(UserService userService){
        this.userService = userService;
    }


    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody UserDto userDto){
        userService.register(userDto);
        return ResponseEntity.ok("Successfully");
    }

    @PreAuthorize("hasAnyRole('USER', 'SELLER')")
    @PostMapping("/update-password")
    public ResponseEntity<?> updatePassword(@RequestBody UserPassword userPassword){
        userService.updatePassword(userPassword);
        return ResponseEntity.ok("Password changed successfully");
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable Long id){
        return userService.getUser(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<UserDto> getUsers(){
        return userService.getUsers();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto addUser(@RequestBody UserDto user){
        return userService.addUser(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public UserDto updateUser(@RequestBody UserDto user,
                           @PathVariable Long id){
        return userService.updateUser(id,user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }


}
