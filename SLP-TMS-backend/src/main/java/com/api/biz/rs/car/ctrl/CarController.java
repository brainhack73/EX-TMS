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
package com.api.biz.rs.car.ctrl;

import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import celest.core.paramaters.FileParams;
import celest.core.paramaters.Params;
import celest.core.paramaters.ParamsFactory;

import com.api.biz.rs.car.svce.CarService;

@Controller
@RequestMapping("/ctrl/rs/car")
public class CarController {

	private static final Log LOG = LogFactory.getLog(CarController.class);

    @Autowired
    private CarService carService;
	
	/**
	 * 차량등록 페이지 이동
	 * @return
	 */
	@RequestMapping
    public String carListPgMove(){
        return "rs/rs_car_list";
    }
	
	/**
	 * 차량 목록 조회
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/listCar")
	public Params listCar(Params inParams){
		LOG.debug("CarController listCar");
		return carService.getCarList(inParams);
	}
	
	/**
	 * 차종구분 목록 조회
	 * @param inParams
	 * @return
	 */
	/*
	@RequestMapping("/listCarType")
	public Params listCarType(Params inParams){
		LOG.debug("CarController listCarType");
		return carService.getCarTypeList(inParams);
	}*/
	
	@RequestMapping("/listCarType")
	@ResponseBody
	public Params listCarType(@RequestParam Map<String, Object> paramMap) {
	    LOG.debug("test 값 = " + paramMap.get("test"));
	    
	    Params params = ParamsFactory.createParams();
	    params.setParam("test", paramMap.get("test"));
	    
	    return carService.getCarTypeList(params);
	}
	
	
	/**
	 * 차량 등록
	 * @param fileParams
	 * @return
	 */
	@RequestMapping("/saveCar")
	public Params saveCar(FileParams fileParams){
		LOG.debug("CarController saveCar");
		return carService.saveCar(fileParams);
	}
	
	/**
	 * 창고 사용승인
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/saveApplyCar")
	public Params saveApplyCar(Params inParams){
		LOG.debug("WhouseController saveApplyCar");
		return carService.saveApplyCar(inParams);
	}
	
	/**
	 * 차량 상세정보 조회
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/carDetail")
	public Params getCarDetail(Params inParams){
		LOG.debug("WhouseController getCarDetail");
		return carService.getCarDetail(inParams);
		
	}
	
	/**
	 * 차량 파일 목록 조회
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/listCarFiles")
	public Params listCarFiles(Params inParams){
		LOG.debug("WhouseController listCarFiles");
		return carService.getCarFileList(inParams);
	}
	
	/**
	 * 차량 등록증 파일 목록 조회
	 * @param fileParams
	 * @return
	 */
	@RequestMapping("/saveCarCardFile")
	public Params saveCarCardFile(FileParams fileParams){
		LOG.debug("CarController saveCarCardFile");
		return carService.saveCarCardFile(fileParams);
	}
	
	/**
	 * 차량 삭제
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/deleteCar")
	public Params deleteCar(Params inParams){
		LOG.debug("CarController deleteCar");
		return carService.deleteCar(inParams);
	}
	
	/**
	 * 차량 공유종료
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/endCar")
	public Params endCar(Params inParams){
		LOG.debug("CarController endCar");
		return carService.saveEndCar(inParams);
	}
	
	/**
	 * 차량,등록증 파일 삭제
	 * @param inParams
	 * @return
	 */
	@RequestMapping("/deleteCarFile")
	public Params deleteCarFile(Params inParams){
		LOG.debug("CarController deleteCarFile");
		return carService.deleteCarFile(inParams);
	}
}
