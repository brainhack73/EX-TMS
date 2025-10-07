package com.api.biz.rs.whouse.svce;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import celest.core.exception.ParagonException;
import celest.core.mvc.stereotype.ParagonService;
import celest.core.paramaters.CommParams;
import celest.core.paramaters.FileParams;
import celest.core.paramaters.Params;
import celest.core.paramaters.ParamsFactory;
import celest.core.paramaters.datatable.CommDataTable;
import celest.core.paramaters.datatable.DataTable;
import celest.core.paramaters.datatable.datarow.DataRow;
//import ist.celest.comm.svce.SmsService;
import celest.core.file.FileManager;

@Service
public class WhouseService extends ParagonService {
	private static final Log LOG = LogFactory.getLog(WhouseService.class);
	
	@Autowired
	private FileManager fileManager;
	
	//@Autowired
	//private SmsService smsService;
	
	public Params getWhouseList(Params inParams){
		LOG.debug("WhouseService getWhouseList");
		return getSqlManager().selectGridParams("dt_whouse", "WhouseService.getWhouseList", inParams);
	}
	
	public Params getWhouseFileList(Params inParams){
		LOG.debug("WhouseService getWhouseFileList");
		return getSqlManager().selectGridParams("dt_files", "WhouseService.getWhouseFileList", inParams);
	}
	
	public Params getWhouseDetail(Params inParams){
		LOG.debug("WhouseService getWhouseDetail");
		return getSqlManager().selectOneParams("WhouseService.getWhouseDetail", inParams);
	}

	public Params saveWhouse(FileParams fileParams){
		LOG.debug("WhouseService getWhouseList");
		Params outParam = ParamsFactory.createOutParams(fileParams);
		String modFlag = fileParams.getString("modFlag");
		
		int cnt = 0;
		
		DataTable fileDt = new CommDataTable();
		if(fileParams.getFiles("files") != null) {
			fileDt = fileManager.saveFile(fileParams.getFiles("files"));
		}
		if(fileDt.size() > 0){
			int whouseFileSeq = fileParams.getInteger("whouseFileSeq");
			if(whouseFileSeq == 0) {
				getSqlManager().insert("WhouseService.insertShFileMSeq", fileParams);
			}
			
			String s_userId = fileParams.getString("s_userId");
			
			for(DataRow dr : fileDt){
				dr.setParam("s_userId", s_userId);
				dr.setParam("whouseFileSeq", fileParams.getInteger("whouseFileSeq"));
				cnt = getSqlManager().insert("WhouseService.insertShFileDSeq", dr);
			}
		}
		
		cnt = 0;
		if("I".equals(modFlag)) {
			cnt += getSqlManager().insert("WhouseService.insertCmWhouse", fileParams);
			cnt += getSqlManager().insert("WhouseService.insertAdWhouse", fileParams);
			cnt += getSqlManager().insert("WhouseService.insertShWhouse", fileParams);
		}else if("U".equals(modFlag)) {
			cnt += getSqlManager().update("WhouseService.updateCmWhouse", fileParams);
			cnt += getSqlManager().update("WhouseService.updateAdWhouse", fileParams);
			//공유종료 > 등록으로 변경시 INSERT
			if("I".equals(fileParams.getString("shFlag"))) {
				cnt += getSqlManager().insert("WhouseService.insertShWhouse", fileParams);
			}else {
				cnt += getSqlManager().update("WhouseService.updateShWhouse", fileParams);
			}
		}
		if(cnt < 3){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setParam("WH_ID", fileParams.getString("whId"));
		outParam.setMsgCd("MSG_COM_SUC_003");
		return outParam;
	}
	
	public Params saveApplyWhouse(Params inParams){
		LOG.debug("WhouseService saveApplyWhouse");
		Params outParam = ParamsFactory.createOutParams(inParams);
		outParam.setMsgTxt("사용승인 되었습니다.");
		
		Params smsParam = new CommParams();
		String shNm = inParams.getString("shNm");
		String smsId = inParams.getString("conId");
		String telNo = "";
		String msgBody = "신청하신 ["+shNm+"] 사용승인 되었습니다.";
		
		int cnt = 0;			
		cnt += getSqlManager().update("WhouseService.updateApplyWhouse", inParams);
		cnt += getSqlManager().insert("WhouseService.insertShMatch", inParams);
		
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

	public Params deleteWhouse(Params inParams){
		LOG.debug("WhouseService deleteWhouse");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = 0;			
		cnt += getSqlManager().update("WhouseService.deleteCmWhouse", inParams);			
		cnt += getSqlManager().update("WhouseService.deleteAdWhouse", inParams);			
		cnt += getSqlManager().update("WhouseService.deleteShWhouse", inParams);
		
		if(cnt < 3){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_006");
		return outParam;
	}
	
	public Params saveEndShWhouse(Params inParams){
		LOG.debug("WhouseService saveEndWhouse");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = 0;			
		cnt += getSqlManager().update("WhouseService.updateEndShWhouse", inParams);
		cnt += getSqlManager().update("WhouseService.updateEndShMatch", inParams);
		cnt += getSqlManager().update("WhouseService.updateCmWhouseShYn", inParams);
		
		if(cnt < 3){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgTxt("공유종료 되었습니다.");
		return outParam;
	}
	
	public Params deleteWhouseFile(Params inParams){
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = getSqlManager().update("WhouseService.deleteWhouseFile", inParams);
		
		if(cnt < 1){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_006");
		return outParam;
	}
}
