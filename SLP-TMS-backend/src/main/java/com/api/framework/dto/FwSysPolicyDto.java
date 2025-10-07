package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.*;

@Getter
@Setter
public class FwSysPolicyDto {

    private Long id;

    @NotNull(message = "비밀번호 최소 길이는 필수입니다.")
    @Min(value = 1, message = "비밀번호 최소 길이는 1 이상이어야 합니다.")
    private Integer passwdMinLimit;

    @NotNull(message = "로그인 최대 시도 횟수는 필수입니다.")
    @Min(value = 1, message = "로그인 최대 시도 횟수는 1 이상이어야 합니다.")
    private Integer loginMaxLimit;

    @NotBlank(message = "대문자 포함 여부는 필수입니다.")
    @Pattern(regexp = "[YN]", message = "대문자 포함 여부는 'Y' 또는 'N'이어야 합니다.")
    private String passwdUppercase;

    @NotBlank(message = "숫자 포함 여부는 필수입니다.")
    @Pattern(regexp = "[YN]", message = "숫자 포함 여부는 'Y' 또는 'N'이어야 합니다.")
    private String passwdNumcase;

    @NotBlank(message = "특수문자 포함 여부는 필수입니다.")
    @Pattern(regexp = "[YN]", message = "특수문자 포함 여부는 'Y' 또는 'N'이어야 합니다.")
    private String passwdSpecialchar;

    @NotNull(message = "대문자 최소 개수는 필수입니다.")
    @Min(value = 0, message = "대문자 최소 개수는 0 이상이어야 합니다.")
    private Integer uppercaseMinLimit;

    @NotNull(message = "숫자 최소 개수는 필수입니다.")
    @Min(value = 0, message = "숫자 최소 개수는 0 이상이어야 합니다.")
    private Integer numcaseMinLimit;

    @NotNull(message = "특수문자 최소 개수는 필수입니다.")
    @Min(value = 0, message = "특수문자 최소 개수는 0 이상이어야 합니다.")
    private Integer specialcharMinLimit;

    @NotBlank(message = "최초 등록자 ID는 필수입니다.")
    @Size(max = 100, message = "최초 등록자 ID는 100자를 초과할 수 없습니다.")
    private String frstUsrId;

    // 수정자 ID는 업데이트 요청에만 필요하므로 nullable 가능
    @Size(max = 100, message = "최종 수정자 ID는 100자를 초과할 수 없습니다.")
    private String lstChgUsrId;
}
