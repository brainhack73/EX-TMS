package com.api.framework.service;


import com.api.framework.entity.FwCommonCode;
import com.api.framework.entity.FwCommonCodeDtl;
import com.api.framework.mapper.CommCodeMapper;
import com.api.framework.repository.FwCommonCodeDtlRepository;
import com.api.framework.repository.FwCommonCodeRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class CommCodeService {
    @Autowired
    private final FwCommonCodeRepository codeRepository;
    @Autowired
    CommCodeMapper mapper;

    @Autowired
    private final FwCommonCodeDtlRepository codeDtlRepository;
    Logger logger = LoggerFactory.getLogger(CommCodeService.class);
    public HashMap<String,Object> commCodeList() {
        HashMap<String,Object> result = new HashMap<>();
        HashMap<String,Object> inDataMap = new HashMap<>();
        //common code : VAL_KIND
        List<FwCommonCode> codeList = codeRepository.findByDelYn("N");
        inDataMap.put("codeList",codeList);
        try {
            result.put("data",inDataMap);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;
    }
    public HashMap<String,Object> commCodeDtlList(@RequestBody HashMap<String, Object> param) {
        HashMap<String,Object> result = new HashMap<>();
        HashMap<String,Object> inDataMap = new HashMap<>();

        try {
            String sCodeGrp = param.get("codeGrp").toString();
            String houseCd = param.get("houseCd").toString();
            String comCd = param.get("comCd").toString();
            List<FwCommonCodeDtl> codeDtlList = codeDtlRepository.findByCodeGrpAndDelYnAndHouseCdAndComCdOrderByOrderSeq(sCodeGrp,"N", houseCd, comCd);
            inDataMap.put("codeDtlList",codeDtlList);
            result.put("data",inDataMap);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;
    }

    public HashMap<String,Object>  commCodeSave(FwCommonCode commonCode, Authentication authentication){
        HashMap<String,Object> result = new HashMap<>();
        try {
            commonCode.setLstChgUsrId(authentication.getName());
            mapper.updateCommCode(commonCode);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;
    }


    @Transactional
    public HashMap<String,Object>  commCodeSaveList (List<FwCommonCode> commonCodeList , Authentication authentication){
        HashMap<String,Object> result = new HashMap<>();

        try {
            for (FwCommonCode commonCode : commonCodeList) {
                commonCode.setFrstRgstDttm(Instant.now());
                commonCode.setFrstUsrId(authentication.getName());
                codeRepository.save(commonCode);
            };
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
        }

        return result;
    }

    @Transactional
    public HashMap<String,Object>  commCodeDeleteList (List<FwCommonCode> commonCodeList , Authentication authentication){
        HashMap<String,Object> result = new HashMap<>();

        try {
            for (FwCommonCode commonCode : commonCodeList) {
                List<FwCommonCodeDtl> list =  codeDtlRepository.findByCodeGrp( commonCode.getCodeGrp());
                if( list == null || list.isEmpty() || list.size()==0){
                    codeRepository.delete(commonCode);
                }else{
                    result.put("message","EXIST");
                    return result;
                }
            };
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
        }

        return result;
    }


    public HashMap<String,Object>  commCodeDtlSave(FwCommonCodeDtl commonCodeDtl,Authentication authentication){

        HashMap<String,Object> result = new HashMap<>();
        try {
            commonCodeDtl.setLstChgUsrId(authentication.getName());
            mapper.updateCommCodeDtl(commonCodeDtl);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;
    }


    @Transactional
    public HashMap<String,Object>  commCodeSaveDtlList (List<FwCommonCodeDtl> commonCodeDtlList , Authentication authentication){
        HashMap<String,Object> result = new HashMap<>();

        try {
            for (FwCommonCodeDtl commonCodeDtl : commonCodeDtlList) {
                commonCodeDtl.setFrstRgstDttm(Instant.now());
                commonCodeDtl.setFrstUsrId(authentication.getName());
                codeDtlRepository.save(commonCodeDtl);
            };
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
        }

        return result;
    }

    @Transactional
    public HashMap<String,Object>  commCodeDeleteDtlList (List<FwCommonCodeDtl> commonCodeDtlList){
        HashMap<String,Object> result = new HashMap<>();

        try {
            for (FwCommonCodeDtl commonCodeDtl : commonCodeDtlList) {
                codeDtlRepository.delete(commonCodeDtl);
            };
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
        }

        return result;
    }

    @Transactional
    public void commCodeDelete(FwCommonCode commonCode, String userId) {
        Optional<FwCommonCode> item = codeRepository.findById(commonCode.getId());
        if(item.isPresent()) {
            item.get().setDelYn("Y");
            item.get().setLstChgDttm(Instant.now());
            item.get().setLstChgUsrId(userId);
            codeRepository.save(item.get());  // 변경 사항을 저장
        }
    }

    @Transactional
    public void codeDtlDelete(FwCommonCodeDtl commonCodeDtl, String userId) {
        Optional<FwCommonCodeDtl> item = codeDtlRepository.findById(commonCodeDtl.getId());
        if(item.isPresent()) {
            item.get().setDelYn("Y");
            item.get().setLstChgDttm(Instant.now());
            item.get().setLstChgUsrId(userId);
            codeDtlRepository.save(item.get());  // 변경 사항을 저장
        }
    }
}