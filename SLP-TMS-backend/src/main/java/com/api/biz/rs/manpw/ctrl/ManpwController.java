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
package com.api.biz.rs.manpw.ctrl;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import celest.core.paramaters.FileParams;
import celest.core.paramaters.Params;
import com.api.biz.rs.manpw.svce.ManpwService;

@Controller
@RequestMapping("/ctrl/rs/manpw")
public class ManpwController {

	private static final Log LOG = LogFactory.getLog(ManpwController.class);

    @Autowired
    private ManpwService manpwService;
	
	@RequestMapping
    public String manpwListPgMove(){
        return "rs/rs_manpw_list";
    }
	
	@RequestMapping("/listManpw")
	public Params listManpw(Params inParams){
		LOG.debug("ManpwController listManpw");
		return manpwService.getManpwList(inParams);
	}
	
	@RequestMapping("/saveManpw")
	public Params saveManpw(FileParams fileParams){
		LOG.debug("ManpwController saveManpw");
		return manpwService.saveManpw(fileParams);
	}
	
	@RequestMapping("/manpwDetail")
	public Params getManpwDetail(Params inParams){
		LOG.debug("ManpwService getManpwDetail");
		return manpwService.getManpwDetail(inParams);
	}
	
	/**
	 * 인력 사용승인
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/saveApplyManpw")
	public Params saveApplyEquip(Params inParams){
		LOG.debug("ManpwService saveWhouse");
		return manpwService.saveApplyManpw(inParams);
	}
	
	@RequestMapping("/listManpwFiles")
	public Params listManpwFiles(Params inParams){
		LOG.debug("ManpwService listManpwFiles");
		return manpwService.getManpwFileList(inParams);
	}
	
	@RequestMapping("/saveManpwLicnFile")
	public Params saveManpwLicnFile(FileParams fileParams){
		LOG.debug("ManpwController saveManpwLicnFile");
		return manpwService.saveManpwLicnFile(fileParams);
	}
	
	@RequestMapping("/deleteManpw")
	public Params deleteManpw(Params inParams){
		LOG.debug("ManpwController deleteManpw");
		return manpwService.deleteManpw(inParams);
	}
	
	@RequestMapping("/endManpw")
	public Params endManpw(Params inParams){
		LOG.debug("ManpwController endManpw");
		return manpwService.saveEndManpw(inParams);
	}
	
	@RequestMapping("/deleteManpwFile")
	public Params deleteManpwFile(Params inParams){
		LOG.debug("ManpwController deleteManpwFile");
		return manpwService.deleteManpwFile(inParams);
	}
}
