package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import javax.validation.constraints.NotBlank;
import java.util.List;

@Getter
@Setter
public class CompanyMemberSelectListRequestDto {
    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;

    @NotBlank(message = "comCd는 필수입니다.")
    private String comCd;

    // 상태 코드 리스트 (선택)
    private List<String> statusCd;

    // 사용자명 (선택)
    private String usrNm;
} 