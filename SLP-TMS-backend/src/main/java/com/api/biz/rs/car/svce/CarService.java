package com.api.biz.rs.car.svce;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import celest.core.mvc.stereotype.SqlManager;
import celest.core.exception.ParagonException;
import celest.core.file.FileManager;
import celest.core.mvc.stereotype.ParagonService;
import celest.core.paramaters.CommParams;
import celest.core.paramaters.FileParams;
import celest.core.paramaters.Params;
import celest.core.paramaters.ParamsFactory;
import celest.core.paramaters.datatable.CommDataTable;
import celest.core.paramaters.datatable.DataTable;
import celest.core.paramaters.datatable.datarow.DataRow;
//import ist.celest.comm.svce.SmsService;

@Service
public class CarService extends ParagonService {
	private static final Log LOG = LogFactory.getLog(CarService.class);
	
	@Autowired
	private FileManager fileManager;
	
	//@Autowired
	//private SmsService smsService;
	
    private final SqlManager sqlManager;

    @Autowired
    public CarService(SqlManager sqlManager) {
        this.sqlManager = sqlManager;
    }

    @Override
    public SqlManager getSqlManager() {
        return this.sqlManager;
    }
	
	public Params getCarList(Params inParams){
		LOG.debug("CarService getCarList");
		return getSqlManager().selectGridParams("dt_car", "CarService.getCarList", inParams);
	}
	
	public Params getCarTypeList(Params inParams){
		LOG.debug("CarService getCarTypeList");
		return getSqlManager().selectGridParams("dt_car_type", "CarService.getCarTypeList", inParams);
	}

	public Params saveCar(FileParams fileParams){
		LOG.debug("CarService saveCar");
		Params outParam = ParamsFactory.createOutParams(fileParams);
		String modFlag = fileParams.getString("modFlag");
		
		int cnt = 0;
		
		DataTable fileDt = new CommDataTable();
		if(fileParams.getFiles("files") != null) {
			fileDt = fileManager.saveFile(fileParams.getFiles("files"));
		}
		if(fileDt.size() > 0){
			int fileMSeq = fileParams.getInteger("carFileSeq");
			
			if(fileMSeq == 0) {
				getSqlManager().insert("CarService.insertShFileMSeq", fileParams);
				LOG.debug("fileParams : " + fileParams);
				fileParams.setParam("carFileSeq", fileParams.getInteger("fileMSeq"));
			}
			
			String s_userId = fileParams.getString("s_userId");
			
			for(DataRow dr : fileDt){
				dr.setParam("s_userId", s_userId);
				dr.setParam("fileMSeq", fileParams.getInteger("carFileSeq"));
//				outParam.setParam("filePath", dr.getString("webPath"));
				LOG.debug("dr :  " + dr);
				cnt += getSqlManager().insert("CarService.insertShFileDSeq", dr);
			}
			
			if(fileDt.size() != cnt) {
				throw new ParagonException("MSG_COM_ERR_015");
			}
		}
		
		cnt = 0;
		if("I".equals(modFlag)) {
			cnt += getSqlManager().insert("CarService.insertCmCar", fileParams);
			cnt += getSqlManager().insert("CarService.insertAdCar", fileParams);
			cnt += getSqlManager().insert("CarService.insertShCar", fileParams);
		}else if("U".equals(modFlag)) {
			cnt += getSqlManager().update("CarService.updateCmCar", fileParams);
			cnt += getSqlManager().update("CarService.updateAdCar", fileParams);
			//공유종료 > 등록으로 변경시 INSERT
			if("I".equals(fileParams.getString("shFlag"))) {
				cnt += getSqlManager().insert("CarService.insertShCar", fileParams);
			}else {
				cnt += getSqlManager().update("CarService.updateShCar", fileParams);
			}
		}
		if(cnt < 3){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setParam("CAR_ID", fileParams.getString("carId"));
		outParam.setMsgCd("MSG_COM_SUC_003");
		return outParam;
	}
	
	public Params saveApplyCar(Params inParams){
		LOG.debug("CarService saveApplyCar");
		Params outParam = ParamsFactory.createOutParams(inParams);
		outParam.setMsgTxt("사용승인 되었습니다.");
		
		Params smsParam = new CommParams();
		String shNm = inParams.getString("shNm");
		String smsId = inParams.getString("conId");
		String telNo = "";
		String msgBody = "신청하신 ["+shNm+"] 사용승인 되었습니다.";
		
		int cnt = 0;			
		cnt += getSqlManager().update("CarService.updateApplyCar", inParams);
		cnt += getSqlManager().insert("CarService.insertShMatch", inParams);
		
		if(cnt < 2){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		telNo = getSqlManager().selectOne("CarService.getUserPhone", inParams);
		
		smsParam.setParam("destName", smsId);
		smsParam.setParam("destPhone", telNo);
		smsParam.setParam("msgBody", msgBody);
		smsParam.setParam("fixMsgType", "auto");
		//smsService.sendSmsWithResponse(smsParam);
		
		return outParam;
	}
	
	public Params getCarDetail(Params inParams){
		LOG.debug("CarService getCarDetail");
		return getSqlManager().selectOneParams("CarService.getCarDetail", inParams);
	}
	
	public Params getCarFileList(Params inParams){
		LOG.debug("CarService getCarFileList");
		return getSqlManager().selectGridParams("dt_files", "CarService.getCarFileList", inParams);
	}

	public Params saveCarCardFile(FileParams fileParams){
		LOG.debug("CarService saveCarCardFile");
		Params outParam = ParamsFactory.createOutParams(fileParams);
		int cnt = 0;
		
		DataTable fileDt = fileManager.saveFile(fileParams.getFiles("files"));
		int fileMSeq = fileParams.getInteger("fileMSeq");
		if(fileMSeq == 0) {
			cnt += getSqlManager().insert("CarService.insertShFileMSeq", fileParams);
			cnt += getSqlManager().update("CarService.updateCarCardFileSeq", fileParams);
			if(cnt < 2) {
				throw new ParagonException("MSG_COM_ERR_015");
			}
		}
		
		String s_userId = fileParams.getString("s_userId");
		
		cnt = 0;
		for(DataRow dr : fileDt){
			dr.setParam("s_userId", s_userId);
			dr.setParam("fileMSeq", fileParams.getInteger("fileMSeq"));
//				outParam.setParam("filePath", dr.getString("webPath"));
			cnt += getSqlManager().insert("CarService.insertShFileDSeq", dr);
		}
		
		if(fileDt.size() != cnt) {
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_003");
		return outParam;
	}

	public Params deleteCar(Params inParams){
		LOG.debug("CarService delCar");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = 0;			
		cnt += getSqlManager().update("CarService.deleteCmCar", inParams);			
		cnt += getSqlManager().update("CarService.deleteAdCar", inParams);			
		cnt += getSqlManager().update("CarService.deleteShCar", inParams);
		
		if(cnt < 3){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_006");
		return outParam;
	}
	
	public Params saveEndCar(Params inParams){
		LOG.debug("CarService saveEndCar");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = 0;			
		cnt += getSqlManager().update("CarService.updateEndCar", inParams);
		cnt += getSqlManager().update("CarService.updateCmCarShYn", inParams);
		
		if(cnt < 2){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_008");
		return outParam;
	}
	
	public Params deleteCarFile(Params inParams){
		LOG.debug("CarService deleteCarFile");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = getSqlManager().update("CarService.deleteCarFile", inParams);
		
		if(cnt < 1){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_006");
		return outParam;
	}
}
