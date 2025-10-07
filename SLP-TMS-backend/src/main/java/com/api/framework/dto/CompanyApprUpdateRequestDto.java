package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class CompanyApprUpdateRequestDto {
    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotBlank(message = "comId는 필수입니다.")
    private String comId;

    @NotNull(message = "user 정보는 필수입니다.")
    private Map<String, Object> user;

    @NotNull(message = "company 정보는 필수입니다.")
    private Map<String, Object> company;

    @NotNull(message = "bizList 정보는 필수입니다.")
    private List<Map<String, Object>> bizList;
} 