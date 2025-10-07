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
public class ShareMatchService extends ParagonService {
	private static final Log LOG = LogFactory.getLog(ShareMatchService.class);


	public Params getShareMatchList(Params inParams){
		LOG.debug("ShareMatchService getShareMatchList" + inParams);
		return getSqlManager().selectGridParams("ShareMatchService.getShareMatchList", inParams);
	}
	
	public Params saveHideYn(Params inParams){
		LOG.debug("ShareMatchService saveHideYn");
		Params outParam = ParamsFactory.createOutParams(inParams);
		
		outParam.setStsCd(200);
		
		String hideYn = inParams.getString("hideYn");
		int cnt = 0;
		for(DataRow dr : inParams.getDataTable("dt_match")){
			dr.setParam("hideYn", hideYn);
			cnt += getSqlManager().update("ShareMatchService.updateHideYn", dr);
		}

		if(cnt != inParams.getDataTable("dt_match").size()) {
			throw new ParagonException("MSG_COM_ERR_015");
		}
		
		outParam.setMsgCd("MSG_COM_SUC_007", new Object[]{cnt});
		
		return outParam;
	}
}
