package com.marketplace.dto;

import com.marketplace.entity.Roles;
import jakarta.persistence.ManyToMany;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class UserDto {
    private Long id;
    private String email;
    private String password;
    private String re_password;
    private String fullName;
    private String phone;
}
