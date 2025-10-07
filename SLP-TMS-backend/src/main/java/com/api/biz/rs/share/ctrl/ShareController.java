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
import com.api.biz.rs.share.svce.ShareService;

@Controller
@RequestMapping("/ctrl/rs/share")
public class ShareController {

	private static final Log LOG = LogFactory.getLog(ShareController.class);

    @Autowired
    private ShareService shareService;
	
	@RequestMapping("/search")
    public String shareSearchListPgMove(){
		LOG.debug("ShareController shareSearchListPgMove");
        return "rs/rs_share_search_list";
    }
	
	@RequestMapping("/search/commuPopup")
	public String shareSearchCommuPopup(){
		LOG.debug("ShareController shareSearchCommuPopup");
		return "rs/rs_share_search_commu_popup";
	}
	
	@RequestMapping("/req/hist")
	public String shareReqHistListPgMove(){
		LOG.debug("ShareController shareReqListPgMove");
		return "rs/rs_share_req_hist_list";
	}
	
	@RequestMapping("/listWhouse")
	public Params listWhouse(Params inParams) {
		LOG.debug("ShareController listWhouse");
		return shareService.getWhouseList(inParams);
	}
	
	@RequestMapping("/listCar")
	public Params listCar(Params inParams) {
		LOG.debug("ShareController listCar");
		return shareService.getCarList(inParams);
	}
	
	@RequestMapping("/listManpw")
	public Params listManpw(Params inParams) {
		LOG.debug("ShareController listCar");
		return shareService.getManpwList(inParams);
	}
	
	@RequestMapping("/listEquip")
	public Params listEquip(Params inParams) {
		LOG.debug("ShareController listEquip");
		return shareService.getEquipList(inParams);
	}
	
	@RequestMapping("/detailWhouse")
	public Params detailWhouse(Params inParams) {
		LOG.debug("ShareController detailWhouse");
		return shareService.getWhouseDetail(inParams);
	}
	
	@RequestMapping("/detailCar")
	public Params detailCar(Params inParams) {
		LOG.debug("ShareController detailCar");
		return shareService.getCarDetail(inParams);
	}
	
	@RequestMapping("/detailManpw")
	public Params detailManpw(Params inParams) {
		LOG.debug("ShareController detailManpw");
		return shareService.getManpwDetail(inParams);
	}
	
	@RequestMapping("/detailEquip")
	public Params detailEquip(Params inParams) {
		LOG.debug("ShareController detailEquip");
		return shareService.getEquipDetail(inParams);
	}
	
	@RequestMapping("/saveApply")
	public Params saveApply(Params inParams) {
		LOG.debug("ShareController saveApply");
		return shareService.saveApply(inParams);
	}
	
	@RequestMapping("/saveBoard")
	public Params saveBoard(Params inParams) {
		LOG.debug("ShareService saveCommu");
		return shareService.saveBoard(inParams);
	}
}
