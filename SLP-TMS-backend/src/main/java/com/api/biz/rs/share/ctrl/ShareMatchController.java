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
import com.api.biz.rs.share.svce.ShareMatchService;

@Controller
@RequestMapping("/ctrl/rs/share/match")
public class ShareMatchController {

	private static final Log LOG = LogFactory.getLog(ShareMatchController.class);

    @Autowired
    private ShareMatchService shareMatchService;
	
    @RequestMapping
	public String shareMatchListPgMove(){
		LOG.debug("ShareMatchController shareMatchListPgMove");
		return "rs/rs_share_match_list";
	}
	
	@RequestMapping("/listMatch")
	public Params listMatch(Params inParams) {
		LOG.debug("ShareMatchController getShareMatchList");
		return shareMatchService.getShareMatchList(inParams);
	}
	
	@RequestMapping("/saveHideYn")
	public Params saveHideYn(Params inParams) {
		LOG.debug("ShareMatchController saveHideYn");
		return shareMatchService.saveHideYn(inParams);
	}
}
