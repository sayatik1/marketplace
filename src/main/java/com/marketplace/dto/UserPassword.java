package com.marketplace.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserPassword {
    private String email;
    private String oldPassword;
    private String newPassword;
    private String re_newPassword;
}
