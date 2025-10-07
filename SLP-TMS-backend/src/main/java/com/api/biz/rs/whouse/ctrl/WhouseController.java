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
package com.api.biz.rs.whouse.ctrl;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import celest.core.paramaters.Params;
import com.api.biz.rs.whouse.svce.WhouseService;
import celest.core.paramaters.FileParams;

@Controller
@RequestMapping("/ctrl/rs/whouse")
public class WhouseController {

	private static final Log LOG = LogFactory.getLog(WhouseController.class);

    @Autowired
    private WhouseService whouseService;
	
	/**
	 * 창고등록 페이지 이동
	 * @return
	 */
	@RequestMapping
    public String whouseListPgMove(){
        return "rs/rs_whouse_list";
    }
	
	/**
	 * 창고 목록 조회
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/listWhouse")
	public Params listWhouse(Params inParams){
		LOG.debug("WhouseController listWhouse");
		return whouseService.getWhouseList(inParams);
	}
	
	/**
	 * 창고 이미지파일 조회
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/listWhouseFiles")
	public Params listWhouseFiles(Params inParams){
		LOG.debug("WhouseController listWhouseFiles");
		return whouseService.getWhouseFileList(inParams);
	}
	
	/**
	 * 창고 상세정보 조회
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/whouseDetail")
	public Params getWhouseDetail(Params inParams){
		LOG.debug("WhouseController getWhouseDetail");
		return whouseService.getWhouseDetail(inParams);
		
	}
	
	/**
	 * 창고 등록
	 * @param fileParams
	 * @return
	 */
	@RequestMapping("/saveWhouse")
	public Params saveWhouse(FileParams fileParams){
		LOG.debug("WhouseController saveWhouse");
		return whouseService.saveWhouse(fileParams);
	}
	
	/**
	 * 창고 사용승인
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/saveApplyWhouse")
	public Params saveApplyWhouse(Params inParams){
		LOG.debug("WhouseController saveWhouse");
		return whouseService.saveApplyWhouse(inParams);
	}
	
	/**
	 * 창고 삭제
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/deleteWhouse")
	public Params deleteWhouse(Params inParams){
		LOG.debug("WhouseController deleteWhouse");
		return whouseService.deleteWhouse(inParams);
	}
	
	/**
	 * 창고 공유종료
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/saveEndShWhouse")
	public Params saveShEndWhouse(Params inParams){
		LOG.debug("WhouseController saveEndShWhouse");
		return whouseService.saveEndShWhouse(inParams);
	}
	
	/**
	 * 창고 파일삭제
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/deleteWhouseFile")
	public Params deleteWhouseFile(Params inParams){
		LOG.debug("WhouseController deleteWhouseFile");
		return whouseService.deleteWhouseFile(inParams);
	}
}
