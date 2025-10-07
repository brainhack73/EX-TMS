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
package com.api.biz.rs.equip.ctrl;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import celest.core.paramaters.FileParams;
import celest.core.paramaters.Params;
import com.api.biz.rs.equip.svce.EquipService;

@Controller
@RequestMapping("/ctrl/rs/equip")
public class EquipController {

	private static final Log LOG = LogFactory.getLog(EquipController.class);

    @Autowired
    private EquipService equipService;
	
	/**
	 * 기자재등록 페이지 이동
	 * @return
	 */
	@RequestMapping
    public String equipListPgMove(){
        return "rs/rs_equip_list";
    }
	
	/**
	 * 기자재 목록 조회
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/listEquip")
	public Params listEquip(Params inParams){
		LOG.debug("EquipController listEquip");
		return equipService.getEquipList(inParams);
	}
	
	/**
	 * 기자재 파일목록 조회
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/listEquipFiles")
	public Params listEquipFiles(Params inParams){
		LOG.debug("EquipController listEquipFiles");
		return equipService.getEquipFileList(inParams);
	}
	
	/**
	 * 기자재 상세정보 조회
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/equipDetail")
	public Params getEquipDetail(Params inParams){
		LOG.debug("EquipController getEquipDetail");
		return equipService.getEquipDetail(inParams);
		
	}
	
	/**
	 * 기자재 사용승인
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/saveApplyEquip")
	public Params saveApplyEquip(Params inParams){
		LOG.debug("WhouseController saveWhouse");
		return equipService.saveApplyEquip(inParams);
	}
	
	/**
	 * 기자재 등록
	 * @param fileParams
	 * @return
	 */
	@RequestMapping("/saveEquip")
	public Params saveEquip(FileParams fileParams){
		LOG.debug("EquipController saveEquip");
		return equipService.saveEquip(fileParams);
	}
	
	/**
	 * 기자재 삭제
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/deleteEquip")
	public Params deleteEquip(Params inParams){
		LOG.debug("EquipController deleteEquip");
		return equipService.deleteEquip(inParams);
	}
	
	/**
	 * 기자재 공유 종료
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/endEquip")
	public Params endEquip(Params inParams){
		LOG.debug("EquipController endEquip");
		return equipService.saveEndEquip(inParams);
	}
	
	/**
	 * 기자재 파일 삭제
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/deleteEquipFile")
	public Params deleteEquipFile(Params inParams){
		LOG.debug("EquipController deleteEquipFile");
		return equipService.deleteEquipFile(inParams);
	}
}
