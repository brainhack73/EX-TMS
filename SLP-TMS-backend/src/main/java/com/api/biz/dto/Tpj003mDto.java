package com.api.biz.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Data
public class Tpj003mDto {
    private String projectId;
    private String isoNo;
    private String sPoolNo;
    private String welder;
    private String startDt;
    private String endDt;
}