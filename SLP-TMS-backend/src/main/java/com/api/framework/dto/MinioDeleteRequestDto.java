package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class MinioDeleteRequestDto {
    @NotBlank(message = "groupKey는 필수입니다.")
    private String groupKey;
} 