package com.api.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class AuthRequest {
    @NotBlank(message = "username은 필수입니다.")
    private String username;
    @NotBlank(message = "password는 필수입니다.")
    private String password;
//    @NotBlank(message = "siteId는 필수입니다.")
//    private String siteId;
}
