package com.api.biz.rs.manpw.svce;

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
public class ManpwService extends ParagonService {
	private static final Log LOG = LogFactory.getLog(ManpwService.class);
	
	@Autowired
	private FileManager fileManager;
	
	//@Autowired
	//private SmsService smsService;
	
	public Params getManpwList(Params inParams){
		LOG.debug("ManpwService getManpwList");
		return getSqlManager().selectGridParams("dt_manpw", "ManpwService.getManpwList", inParams);
	}
	
	public Params saveManpw(FileParams fileParams){
		LOG.debug("ManpwService saveManpw");
		Params outParam = ParamsFactory.createOutParams(fileParams);
		String modFlag = fileParams.getString("modFlag");
		
		int cnt = 0;
		
		DataTable fileDt = new CommDataTable();
		if(fileParams.getFiles("files") != null) {
			fileDt = fileManager.saveFile(fileParams.getFiles("files"));
		}
		if(fileDt.size() > 0){
			int fileMSeq = fileParams.getInteger("manpwFileSeq");
			
			if(fileMSeq == 0) {
				getSqlManager().insert("ManpwService.insertShFileMSeq", fileParams);
				LOG.debug("fileParams : " + fileParams);
				fileParams.setParam("manpwFileSeq", fileParams.getInteger("fileMSeq"));
			}
			
			String s_userId = fileParams.getString("s_userId");
			
			for(DataRow dr : fileDt){
				dr.setParam("s_userId", s_userId);
				dr.setParam("fileMSeq", fileParams.getInteger("manpwFileSeq"));
//				outParam.setParam("filePath", dr.getString("webPath"));
				LOG.debug("dr :  " + dr);
				cnt += getSqlManager().insert("ManpwService.insertShFileDSeq", dr);
			}
			
			if(fileDt.size() != cnt) {
				throw new ParagonException("MSG_COM_ERR_015");
			}
		}
		
		cnt = 0;
		if("I".equals(modFlag)) {
			cnt += getSqlManager().insert("ManpwService.insertCmManpw", fileParams);
			cnt += getSqlManager().insert("ManpwService.insertAdManpw", fileParams);
			cnt += getSqlManager().insert("ManpwService.insertShManpw", fileParams);
		}else if("U".equals(modFlag)) {
			cnt += getSqlManager().update("ManpwService.updateCmManpw", fileParams);
			cnt += getSqlManager().update("ManpwService.updateAdManpw", fileParams);
			//공유종료 > 등록으로 변경시 INSERT
			if("I".equals(fileParams.getString("shFlag"))) {
				cnt += getSqlManager().insert("ManpwService.insertShManpw", fileParams);
			}else {
				cnt += getSqlManager().update("ManpwService.updateShManpw", fileParams);
			}
		}
		if(cnt < 3){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setParam("MANPW_NO", fileParams.getString("manpwNo"));
		outParam.setMsgCd("MSG_COM_SUC_003");
		return outParam;
	}
	
	public Params getManpwDetail(Params inParams){
		LOG.debug("ManpwService getManpwDetail");
		return getSqlManager().selectOneParams("ManpwService.getManpwDetail", inParams);
	}
	
	public Params getManpwFileList(Params inParams){
		LOG.debug("ManpwService getManpwFileList");
		return getSqlManager().selectGridParams("dt_files", "ManpwService.getManpwFileList", inParams);
	}

	public Params saveManpwLicnFile(FileParams fileParams){
		LOG.debug("ManpwService saveManpwLicnFile");
		Params outParam = ParamsFactory.createOutParams(fileParams);
		int cnt = 0;
		
		DataTable fileDt = fileManager.saveFile(fileParams.getFiles("files"));
		int fileMSeq = fileParams.getInteger("fileMSeq");
		if(fileMSeq == 0) {
			cnt += getSqlManager().insert("ManpwService.insertShFileMSeq", fileParams);
			cnt += getSqlManager().update("ManpwService.updateManpwLicnFileSeq", fileParams);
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
			cnt += getSqlManager().insert("ManpwService.insertShFileDSeq", dr);
		}
		
		if(fileDt.size() != cnt) {
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_003");
		return outParam;
	}
	
	public Params saveApplyManpw(Params inParams){
		LOG.debug("ManpwService saveApplyManpw");
		Params outParam = ParamsFactory.createOutParams(inParams);
		outParam.setMsgTxt("사용승인 되었습니다.");
		
		Params smsParam = new CommParams();
		String shNm = inParams.getString("shNm");
		String smsId = inParams.getString("conId");
		String telNo = "";
		String msgBody = "신청하신 ["+shNm+"]님 사용승인 되었습니다.";
		
		int cnt = 0;			
		cnt += getSqlManager().update("ManpwService.updateApplyManpw", inParams);
		cnt += getSqlManager().insert("ManpwService.insertShMatch", inParams);
		
		if(cnt < 2){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		telNo = getSqlManager().selectOne("ManpwService.getUserPhone", inParams);
		
		smsParam.setParam("destName", smsId);
		smsParam.setParam("destPhone", telNo);
		smsParam.setParam("msgBody", msgBody);
		smsParam.setParam("fixMsgType", "auto");
		//smsService.sendSmsWithResponse(smsParam);
		
		return outParam;
	}

	public Params deleteManpw(Params inParams){
		LOG.debug("ManpwService delManpw");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = 0;			
		cnt += getSqlManager().update("ManpwService.deleteCmManpw", inParams);			
		cnt += getSqlManager().update("ManpwService.deleteAdManpw", inParams);			
		cnt += getSqlManager().update("ManpwService.deleteShManpw", inParams);
		
		if(cnt < 3){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_006");
		return outParam;
	}
	
	public Params saveEndManpw(Params inParams){
		LOG.debug("ManpwService saveEndManpw");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = 0;			
		cnt += getSqlManager().update("ManpwService.updateEndManpw", inParams);
		cnt += getSqlManager().update("ManpwService.updateCmManpwShYn", inParams);
		
		if(cnt < 2){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_008");
		return outParam;
	}
	
	public Params deleteManpwFile(Params inParams){
		LOG.debug("ManpwService deleteManpwFile");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		int cnt = getSqlManager().update("ManpwService.deleteManpwFile", inParams);
		
		if(cnt < 1){
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_006");
		return outParam;
	}

}
