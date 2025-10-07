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
public class ShareService extends ParagonService {
	private static final Log LOG = LogFactory.getLog(ShareService.class);

	//@Autowired
	//private SmsService smsService;

	public Params getWhouseList(Params inParams) {
		LOG.debug("ShareService getWhouseList");
		return getSqlManager().selectGridParams("dt_sh_list", "ShareService.getWhouseList", inParams);
	}

	public Params getWhouseDetail(Params inParams) {
		LOG.debug("ShareService getWhouseDetail");
		Params outParams = getSqlManager().selectOneParams("ShareService.getWhouseDetail", inParams);
		outParams.setDataTable("dt_files", getSqlManager().selectDataTable("ShareService.getFileList", inParams));
		return outParams;
	}

	public Params getCarList(Params inParams) {
		LOG.debug("ShareService getCarList");
		return getSqlManager().selectGridParams("dt_sh_list", "ShareService.getCarList", inParams);
	}

	public Params getCarDetail(Params inParams) {
		LOG.debug("ShareService getCarDetail");
		Params outParams = getSqlManager().selectOneParams("ShareService.getCarDetail", inParams);
		outParams.setDataTable("dt_files", getSqlManager().selectDataTable("ShareService.getFileList", inParams));
		outParams.setDataTable("dt_files2", getSqlManager().selectDataTable("ShareService.getSubFileList", inParams));
		return outParams;
	}

	public Params getManpwList(Params inParams) {
		LOG.debug("ShareService getManpwList");
		return getSqlManager().selectGridParams("dt_sh_list", "ShareService.getManpwList", inParams);
	}

	public Params getManpwDetail(Params inParams) {
		LOG.debug("ShareService getManpwDetail");
		Params outParams = getSqlManager().selectOneParams("ShareService.getManpwDetail", inParams);
		outParams.setDataTable("dt_files", getSqlManager().selectDataTable("ShareService.getFileList", inParams));
		outParams.setDataTable("dt_files2", getSqlManager().selectDataTable("ShareService.getSubFileList", inParams));
		return outParams;
	}

	public Params getEquipList(Params inParams) {
		LOG.debug("ShareService getEquipList");
		return getSqlManager().selectGridParams("dt_sh_list", "ShareService.getEquipList", inParams);
	}

	public Params getEquipDetail(Params inParams) {
		LOG.debug("ShareService getEquipDetail");
		Params outParams = getSqlManager().selectOneParams("ShareService.getEquipDetail", inParams);
		outParams.setDataTable("dt_files", getSqlManager().selectDataTable("ShareService.getFileList", inParams));
		return outParams;
	}

	public Params saveApply(Params inParams) {
		LOG.debug("ShareService saveApply");
		Params outParam = ParamsFactory.createOutParams(inParams);
		outParam.setStsCd(200);
		outParam.setMsgTxt("사용신청 되었습니다.");

		Params smsParam = new CommParams();
		String shNm = inParams.getString("shNm");
		String smsId = inParams.getString("supId");
		String telNo = inParams.getString("telNo");
		String msgBody = "등록하신 [" + shNm + "]에 사용신청이 접수되었습니다.\n";
		msgBody += "사용승인을 부탁드립니다.";

		int cnt = 0;
		cnt += getSqlManager().insert("ShareService.insertApplyMatch", inParams);
		cnt += getSqlManager().update("ShareService.updateShUseYn", inParams);

		if (cnt < 2) {
			throw new ParagonException("MSG_COM_ERR_015");
		}

		smsParam.setParam("destName", smsId);
		smsParam.setParam("destPhone", telNo);
		smsParam.setParam("msgBody", msgBody);
		smsParam.setParam("fixMsgType", "auto");
		//smsService.sendSmsWithResponse(smsParam);

		return outParam;
	}

	public Params saveBoard(Params inParams) {
		LOG.debug("ShareService saveBoard");
		Params outParam = ParamsFactory.createOutParams(inParams);

		int cnt = 0;
		cnt += getSqlManager().insert("ShareService.insertBoard", inParams);

		if (cnt < 1) {
			outParam.setMsgCd("MSG_COM_ERR_015");
			outParam.setStsCd(300);
		} else {
			outParam.setStsCd(200);
			outParam.setMsgTxt("소통등록 되었습니다.");
		}
		return outParam;
	}
}
