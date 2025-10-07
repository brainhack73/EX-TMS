/**
 * Copyright (c) 2024 FlyingIST RND, Inc.
 * All right reserved.
 *
 * This software is the confidential and proprietary information of FlyingIST, Inc.
 * You shall not disclose such Confidential Information and
 * shall use it only in accordance with the terms of the license agreement
 * you entered into with FlyingIST.
 *
 * Revision History
 * Author              		Date       		Description
 * ------------------   --------------    ------------------
 * seongjin         	2024. 10. 05. 		First Draft.
 */
package com.api.biz.rs.share.ctrl;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import celest.core.paramaters.Params;
import com.api.biz.rs.share.svce.ShareBoardService;

@Controller
@RequestMapping("/ctrl/rs/share/board")
public class ShareBoardController {

	private static final Log LOG = LogFactory.getLog(ShareBoardController.class);

    @Autowired
    private ShareBoardService shareBoardService;
	
	@RequestMapping
    public String shareBoardListPgMove(){
		LOG.debug("ShareService shareSearchListPgMove");
        return "rs/rs_share_board_list";
    }
	
	@RequestMapping("/popup")
	public String shareBoardPopupPgMove(){
		LOG.debug("ShareService shareBoardPopupPgMove");
		return "rs/rs_share_board_popup";
	}
	
	@RequestMapping("/listBoard")
	public Params listBoard(Params inParams) {
		return shareBoardService.getShareBoardList(inParams);
	}
	
	@RequestMapping("/saveBoard")
	public Params saveBoard(Params inParams) {
		LOG.debug("ShareService saveBoard");
		return shareBoardService.saveBoard(inParams);
	}
}
