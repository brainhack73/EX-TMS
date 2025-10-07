package com.api.dto;

import com.api.framework.entity.FwBoardMgt;
import com.api.framework.entity.FwRoleMenu;
import com.api.utils.mybatis.aliases.CHashMap;
import lombok.Data;

import java.util.List;

@Data
public class InitDTO {
	private String userId;
	private String userName;
	private String Role;
	private String siteId;
	private String houseCd;
	private String houseDesc;
	private String comCd;
	private List<CHashMap> menus;
	private List<FwBoardMgt> board;
	private List<CHashMap> noticeList;
}
