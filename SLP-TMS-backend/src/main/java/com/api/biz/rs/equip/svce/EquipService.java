package com.api.biz.rs.equip.svce;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
public class EquipService extends ParagonService {
	private static final Log LOG = LogFactory.getLog(EquipService.class);
	
	@Autowired
	private FileManager fileManager;
	
	//@Autowired
	//private SmsService smsService;
	
	public Params getEquipList(Params inParams){
		LOG.debug("EquipService getEquipList");
		return getSqlManager().selectGridParams("dt_equip", "EquipService.getEquipList", inParams);
	}
	
	public Params getEquipFileList(Params inParams){
		LOG.debug("EquipService getEquipFileList");
		return getSqlManager().selectGridParams("dt_files", "EquipService.getEquipFileList", inParams);
	}
	
	public Params getEquipDetail(Params inParams){
		LOG.debug("EquipService getEquipDetail : " + inParams);
		return getSqlManager().selectOneParams("EquipService.getEquipDetail", inParams);
	}

	public Params saveEquip(FileParams fileParams){
		LOG.debug("EquipService saveEquip");
		Params outParam = ParamsFactory.createOutParams(fileParams);
		String modFlag = fileParams.getString("modFlag");
		
		int cnt = 0;
		
		DataTable fileDt = new CommDataTable();
		if(fileParams.getFiles("files") != null) {
			fileDt = fileManager.saveFile(fileParams.getFiles("files"));
		}
		if(fileDt.size() > 0){
			int equipFileSeq = fileParams.getInteger("equipFileSeq");
			if(equipFileSeq == 0) {
				getSqlManager().insert("EquipService.insertShFileMSeq", fileParams);
			}
			
			String s_userId = fileParams.getString("s_userId");
			
			for(DataRow dr : fileDt){
				dr.setParam("s_userId", s_userId);
				dr.setParam("equipFileSeq", fileParams.getInteger("equipFileSeq"));
				cnt = getSqlManager().insert("EquipService.insertShFileDSeq", dr);
			}
		}
		
		cnt = 0;
		
		if("I".equals(modFlag)) {
			cnt += getSqlManager().insert("EquipService.insertCmEquip", fileParams);				
			cnt += getSqlManager().insert("EquipService.insertAdEquip", fileParams);
			cnt += getSqlManager().insert("EquipService.insertShEquip", fileParams);
		}else if("U".equals(modFlag)) {
			cnt += getSqlManager().update("EquipService.updateCmEquip", fileParams);
			cnt += getSqlManager().update("EquipService.updateAdEquip", fileParams);
			//공유종료 > 등록으로 변경시 INSERT
			if("I".equals(fileParams.getString("shFlag"))) {
				cnt += getSqlManager().insert("EquipService.insertShEquip", fileParams);
			}else {
				cnt += getSqlManager().update("EquipService.updateShEquip", fileParams);
			}
		}
		if(cnt < 3){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		
		LOG.debug("fileParams equipId : " + fileParams.getString("equipId"));
		LOG.debug("fileParams equipCd : " + fileParams.getString("equipCd"));
		LOG.debug("fileParams : " + fileParams);
		outParam.setParam("EQUIP_ID", fileParams.getString("equipId"));
		outParam.setParam("EQUIP_CD", fileParams.getString("equipCd"));
		outParam.setMsgCd("MSG_COM_SUC_003");
		return outParam;
	}
	
	public Params saveApplyEquip(Params inParams){
		LOG.debug("EquipService saveApplyEquip");
		Params outParam = ParamsFactory.createOutParams(inParams);
		outParam.setMsgTxt("사용승인 되었습니다.");
		
		Params smsParam = new CommParams();
		String shNm = inParams.getString("shNm");
		String smsId = inParams.getString("conId");
		String telNo = "";
		String msgBody = "신청하신 ["+shNm+"] 사용승인 되었습니다.";
		
		int cnt = 0;			
		cnt += getSqlManager().update("EquipService.updateApplyEquip", inParams);
		cnt += getSqlManager().insert("EquipService.insertShMatch", inParams);
		
		if(cnt < 2){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		telNo = getSqlManager().selectOne("WhouseService.getUserPhone", inParams);
		
		smsParam.setParam("destName", smsId);
		smsParam.setParam("destPhone", telNo);
		smsParam.setParam("msgBody", msgBody);
		smsParam.setParam("fixMsgType", "auto");
		//smsService.sendSmsWithResponse(smsParam);
		
		return outParam;
	}

	public Params deleteEquip(Params inParams){
		LOG.debug("EquipService delEquip");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = 0;			
		cnt += getSqlManager().update("EquipService.deleteCmEquip", inParams);			
		cnt += getSqlManager().update("EquipService.deleteAdEquip", inParams);			
		cnt += getSqlManager().update("EquipService.deleteShEquip", inParams);
		
		if(cnt < 3){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_006");
		return outParam;
	}
	
	public Params saveEndEquip(Params inParams){
		LOG.debug("EquipService saveEndEquip");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = 0;			
		cnt += getSqlManager().update("EquipService.updateEndEquip", inParams);
		cnt += getSqlManager().update("EquipService.updateCmEquipShYn", inParams);
		
		if(cnt < 2){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_008");
		return outParam;
	}
	
	public Params deleteEquipFile(Params inParams){
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = getSqlManager().update("EquipService.deleteEquipFile", inParams);
		
		if(cnt < 1){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_006");
		return outParam;
	}
}