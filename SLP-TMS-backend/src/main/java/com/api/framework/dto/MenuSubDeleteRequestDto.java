package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class MenuSubDeleteRequestDto {
    @NotNull(message = "uid는 필수입니다.")
    private Long uid;
} 