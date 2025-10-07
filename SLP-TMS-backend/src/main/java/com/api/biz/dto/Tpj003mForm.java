package com.api.biz.dto;

import lombok.Getter;
import lombok.Setter;

import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@ToString
public class Tpj003mForm {

    private String houseCd;
    private String comCd;
    private String prjId;
    private String isoNo;
    private String spoolNo;
    private String jointNo;
    private String prdSrlNo;
    private String wdngDt;
    private String strtTm;
    private String endTm;
    private String wrkrId;
    private String fileName;
    private MultipartFile file; // 첨부 파일

    private Long wdngNo;
    private String InspRsltCd;
    private String failRsnCd;
    private String inspNote;
}
