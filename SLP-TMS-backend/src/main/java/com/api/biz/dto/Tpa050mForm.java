package com.api.biz.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import java.time.Instant;

@Getter
@Setter
@ToString
public class Tpa050mForm {
    // 복합키 관련 필드
    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;
    @NotBlank(message = "usrId는 필수입니다.")
    private String usrId;
    @NotBlank(message = "comId는 필수입니다.")
    private String comId;

    // 엔티티 필드
    @NotBlank(message = "usrPw는 필수입니다.")
    private String usrPw;
    @NotBlank(message = "usrNm은 필수입니다.")
    private String usrNm;
    @NotBlank(message = "usrEmail은 필수입니다.")
    private String usrEmail;
    private String aprvdEmailYn;
    private String usrTelNo;
    @NotBlank(message = "usrHhpNo는 필수입니다.")
    private String usrHhpNo;
    private Instant lstLginDttm;
    private Instant wthdrwlDttm;
    private Instant rgtAprvlDttm;
    @NotBlank(message = "admYn은 필수입니다.")
    private String admYn;
    @NotBlank(message = "usrStCd는 필수입니다.")
    private String usrStCd;
    private String usrAgrmnt;
    private Instant usrAgrmntDttm;
    private String delYn;
    private String frstUsrId;
    private Instant frstRgstDttm;
    private String lstChgUsrId;
    private Instant lstChgDttm;
}