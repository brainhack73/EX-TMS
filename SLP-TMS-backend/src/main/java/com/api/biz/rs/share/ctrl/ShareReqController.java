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
import com.api.biz.rs.share.svce.ShareReqService;

@Controller
@RequestMapping("/ctrl/rs/share/req")
public class ShareReqController {

	private static final Log LOG = LogFactory.getLog(ShareReqController.class);

    @Autowired
    private ShareReqService shareReqService;
	
    @RequestMapping
	public String shareReqListPgMove(){
		LOG.debug("ShareController shareReqListPgMove");
		return "rs/rs_share_req_list";
	}
	
	@RequestMapping("/listReq")
	public Params listReq(Params inParams) {
		LOG.debug("ShareMatchController getShareMatchList");
		return shareReqService.getShareReqList(inParams);
	}
	
	@RequestMapping("/saveReqBoard")
	public Params saveReqBoard(Params inParams) {
		LOG.debug("ShareMatchController saveReq");
		return shareReqService.saveReqBoard(inParams);
	}
	
	@RequestMapping("/saveResBoard")
	public Params saveResBoard(Params inParams) {
		LOG.debug("ShareMatchController saveRes");
		return shareReqService.saveResBoard(inParams);
	}
	
	@RequestMapping("/saveReqMatch")
	public Params saveReqMatch(Params inParams) {
		LOG.debug("ShareMatchController saveRes");
		return shareReqService.saveReqMatch(inParams);
	}
}
