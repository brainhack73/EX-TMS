package com.api.framework.dto;

import com.api.framework.entity.FwUser;
import lombok.Data;
import java.time.Instant;


@Data
public class FwUserDTO {
    private Long id;
    private String userId;
    private String nickNm;
    private String siteId;
    private String status;
    private Instant frstRgstDttm;
    private Instant lstChgDttm;
    private String lstChgUsrId;
    private String frstUsrId;
    private int loginCnt;

    public FwUserDTO(FwUser fwUser) {
        this.id = fwUser.getId();
        this.userId = fwUser.getUserId();
        this.nickNm = fwUser.getNickNm();
        this.siteId = fwUser.getSiteId();
        this.status = fwUser.getStatus();
        this.frstRgstDttm = fwUser.getFrstRgstDttm();
        this.lstChgDttm = fwUser.getLstChgDttm();
        this.lstChgUsrId = fwUser.getLstChgUsrId();
        this.frstUsrId = fwUser.getFrstUsrId();
        this.loginCnt = fwUser.getLoginCnt();
    }
}
