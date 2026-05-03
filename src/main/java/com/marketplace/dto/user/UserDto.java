package com.marketplace.dto.user;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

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
