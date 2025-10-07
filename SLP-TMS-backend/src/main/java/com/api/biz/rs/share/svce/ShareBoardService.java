package com.api.biz.rs.share.svce;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import celest.core.exception.ParagonException;
import celest.core.mvc.stereotype.ParagonService;
import celest.core.paramaters.CommParams;
import celest.core.paramaters.Params;
import celest.core.paramaters.ParamsFactory;
//import ist.celest.comm.svce.SmsService;

@Service
public class ShareBoardService extends ParagonService {
	private static final Log LOG = LogFactory.getLog(ShareBoardService.class);
	
	//@Autowired
	//private SmsService smsService;

	public Params getShareBoardList(Params inParams){
		LOG.debug("ShareBoardService getShareBoardList");
		return getSqlManager().selectGridParams("ShareBoardService.getShareBoardList", inParams);
	}
	
	public Params saveBoard(Params inParams){
		LOG.debug("ShareBoardService saveBoard");
		Params outParam = ParamsFactory.createOutParams(inParams);
		outParam.setStsCd(200);
		Params smsParam = new CommParams();
		String shNm = inParams.getString("shNm");
		String smsId = inParams.getString("smsId");
		String telNo = inParams.getString("telNo");
		
		String msgBody  = "등록하신 ["+shNm+"]에 답변이 등록되었습니다.\n";
		int cnt = 0;
		if("I".equals(inParams.getString("modFlag"))) {
			cnt += getSqlManager().insert("ShareBoardService.insertBoard", inParams);
			outParam.setMsgTxt("소통등록 되었습니다.");
			//sms 전송 parameter
			smsParam.setParam("subject", "소통등록");
			msgBody  = "등록하신 ["+shNm+"]에 문의가 등록되었습니다\n";
			msgBody += "답변 진행 부탁드립니다.";
		}else {
			cnt += getSqlManager().update("ShareBoardService.updateBoard", inParams);
			outParam.setMsgTxt("답변등록 되었습니다.");
			//sms 전송 parameter
			smsParam.setParam("subject", "소통답변");
			
			telNo = getSqlManager().selectOne("ShareBoardService.getUserPhone", inParams);
			LOG.debug("telNo : " + telNo);
		}
				
		if(cnt < 1) {
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		
		
		smsParam.setParam("destName", smsId);
		smsParam.setParam("destPhone", telNo);
		smsParam.setParam("msgBody", msgBody);
		smsParam.setParam("fixMsgType", "auto");
//		smsParams.setParam("sendTime", "");
		//smsService.sendSmsWithResponse(smsParam);
		
		return outParam;
	}
}
