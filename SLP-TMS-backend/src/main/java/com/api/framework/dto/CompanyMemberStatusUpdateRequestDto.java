package com.api.framework.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Getter
@Setter
@ToString
public class CompanyMemberStatusUpdateRequestDto {
    @NotBlank(message = "houseCd는 필수입니다.")
    private String houseCd;
    
    @NotBlank(message = "comCd는 필수입니다.")
    private String comCd;
    
    private List<MemberStatusUpdate> memberList;
    
    @Getter
    @Setter
    @ToString
    public static class MemberStatusUpdate {
        @NotBlank(message = "usrId는 필수입니다.")
        private String usrId;
        
        @NotBlank(message = "usrStCd는 필수입니다.")
        private String usrStCd;
    }
}
