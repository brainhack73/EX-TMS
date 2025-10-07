package com.api.biz.rs.share.svce;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import celest.core.exception.ParagonException;
import celest.core.mvc.stereotype.ParagonService;
import celest.core.paramaters.Params;
import celest.core.paramaters.ParamsFactory;
import celest.core.paramaters.datatable.datarow.DataRow;

@Service
public class ShareReqService extends ParagonService {
	private static final Log LOG = LogFactory.getLog(ShareReqService.class);


	public Params getShareReqList(Params inParams){
		LOG.debug("ShareReqService getShareMatchList" + inParams);
		return getSqlManager().selectGridParams("ShareReqService.getShareReqList", inParams);
	}
	
	public Params saveReqBoard(Params inParams){
		LOG.debug("ShareReqService saveReqBoard");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		outParam.setStsCd(200);
		
		String modFlag = inParams.getString("modFlag");
		String msgCd = "MSG_COM_SUC_003";
		
		int cnt = 0;
		if("I".equals(modFlag)) {
			cnt += getSqlManager().insert("ShareReqService.insertReqBoard", inParams);
		}else if("U".equals(modFlag)) {
			cnt += getSqlManager().update("ShareReqService.updateReqBoard", inParams);
		}else if("D".equals(modFlag)) {
			cnt += getSqlManager().update("ShareReqService.deleteReqBoard", inParams);
			msgCd = "MSG_COM_SUC_006";
		}
		
		if(cnt < 1) {
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd(msgCd);
		
		return outParam;
	}
	
	public Params saveResBoard(Params inParams){
		LOG.debug("ShareReqService saveResBoard");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		outParam.setStsCd(200);
		
		String modFlag = inParams.getString("modFlag");
		String msgCd = "MSG_COM_SUC_003";
		
		int cnt = 0;
		if("I".equals(modFlag)) {
			cnt += getSqlManager().insert("ShareReqService.updateResBoard", inParams);
		}else if("U".equals(modFlag)) {
			cnt += getSqlManager().update("ShareReqService.updateResBoard", inParams);
		}else if("D".equals(modFlag)) {
			cnt += getSqlManager().update("ShareReqService.deleteResBoard", inParams);
			msgCd = "MSG_COM_SUC_006";
		}
		
		if(cnt < 1) {
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd(msgCd);
		
		return outParam;
	}
	
	public Params saveReqMatch(Params inParams){
		LOG.debug("ShareReqService saveReqMatch");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		outParam.setStsCd(200);
		
		int cnt = getSqlManager().update("ShareReqService.saveReqMatch", inParams);
		
		if(cnt < 1) {
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgTxt("완료처리 되었습니다.");
		
		return outParam;
	}
}
