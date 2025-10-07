
package com.api.framework.service;

import com.api.framework.dto.FwBoardDtDto;
import com.api.framework.entity.FwAttach;
import com.api.framework.entity.FwBoardComment;
import com.api.framework.entity.FwBoardDt;
import com.api.framework.mapper.BoardMapper;
import com.api.framework.repository.FwAttachRepository;
import com.api.framework.repository.FwBoardCommentRepository;
import com.api.framework.repository.FwBoardDtRepository;
import com.api.framework.repository.FwBoardLikeHisRepository;
import com.api.utils.mybatis.aliases.CHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import com.api.framework.dto.BoardListRequestDto;

@Service
public class BoardService {

  @Autowired
  BoardMapper mapper;

  @Autowired
  FwBoardDtRepository fwBoardDtRepository;

  @Autowired
  FwBoardLikeHisRepository fwBoardLikeHisRepository;

  @Autowired
  FwBoardCommentRepository fwBoardCommentRepository;

  @Autowired
  MinioService minioService;

  @Autowired
  FwAttachRepository fwAttachRepository;


    Logger logger = LoggerFactory.getLogger(BoardService.class);
    @Autowired
    private BoardMapper boardMapper;


    public HashMap<String,Object>selectBoardList(BoardListRequestDto param) {
      HashMap<String,Object> result = new HashMap<>();
      try {
          String boardType = null; // 필요시 param에서 추출
          List<CHashMap>  list  =  mapper.selectBoardList(param);
          result.put("data",list);
          result.put("message","SUCCESS");
      }catch (Exception e){
          result.put("message","FAIL");
          //e.printStackTrace();
      }
      return result;
  }

    public HashMap<String,Object>selectBoardItem(FwBoardDt param) {
        HashMap<String,Object> result = new HashMap<>();
        logger.info("############# selectBoardItem {}", param);
        try {
            Optional<FwBoardDt> entity = fwBoardDtRepository.findById(param.getId());
            if (entity.isPresent()) {
                String fileKey = entity.get().getAttachFileKey();
                logger.info("############# fileKey {}", fileKey);

                if (fileKey != null) {
                    if (fileKey.startsWith("FILE-")) {
                        // FILE-로 시작하는 경우 처리
                        FwAttach fwAttach = fwAttachRepository.findByFileKey(fileKey);
                        List<FwAttach> fwAttachList = new ArrayList<>();
                        fwAttachList.add(fwAttach);
                        result.put("files", fwAttachList);
                    } else if (fileKey.startsWith("GROUP-")) {
                        // GROUP-으로 시작하는 경우 처리
                        List<FwAttach> fwAttachList = fwAttachRepository.findByGroupKey(fileKey);
                        result.put("files", fwAttachList);
                    }
                }
            }

            result.put("data",entity);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;

    }

    @Transactional
    public HashMap<String, Object> saveBoardItem(FwBoardDtDto param, Authentication auth) {
        HashMap<String, Object> result = new HashMap<>();

        try {
            FwBoardDt newEntity = param.toEntity(); // ★ toEntity()는 딱 한 번만 호출
            newEntity.setFrstRgstDttm(Instant.now());
            newEntity.setFrstUsrId(auth.getName());

            if (param.getFile() != null) {
                String boardId = String.valueOf(param.getBoardId());
                HashMap<String, Object> resultMap = minioService.uploadFiles(param.getFile(), auth.getName(), boardId, param);

                if (!resultMap.containsKey("fileKey")) {
                    result.put("message", "FAIL");
                    result.put("error", "파일 업로드 실패");
                    return result;
                }
                String fileKey = resultMap.get("fileKey").toString();
                newEntity.setAttachFileKey(fileKey);
            }

            if (newEntity.getId() != null) {
                Optional<FwBoardDt> opEntity = fwBoardDtRepository.findById(newEntity.getId());

                if (opEntity.isPresent()) {
                    FwBoardDt existingEntity = opEntity.get();
                    existingEntity.setFrstRgstDttm(Instant.now());
                    existingEntity.setFrstUsrId(auth.getName());
                    BeanUtils.copyProperties(newEntity, existingEntity, "frstRgstDttm", "frstUsrId"); // 생성정보 유지하고 덮어쓰기
                    existingEntity.setLstChgDttm(Instant.now()); // @LastModifiedDate 없으면 수동 설정
                    fwBoardDtRepository.save(existingEntity);
                } else {
                    // ID는 있는데 DB에 없음 → 예외처리 또는 신규 저장?
                    fwBoardDtRepository.save(newEntity); // 또는 throw 예외
                }
            } else {
                // 신규 저장
                fwBoardDtRepository.save(newEntity);
            }

            result.put("message", "SUCCESS");
        } catch (Exception e) {
            logger.error("게시글 저장 실패: {}", e.getMessage(), e);
            result.put("message", "FAIL");
            result.put("error", e.getMessage());
        }

        return result;
    }

    public HashMap<String,Object>deleteBoardItem(FwBoardDt param) {
        HashMap<String,Object> result = new HashMap<>();
        try {
            fwBoardDtRepository.deleteById(param.getId());
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;

    }

    public HashMap<String,Object>viewCntUpate(HashMap<String,Object> param) {
        HashMap<String,Object> result = new HashMap<>();
        try {
            mapper.viewCntUpate(param);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;

    }

    public HashMap<String,Object>likeAdd(HashMap<String,Object> param) {
        logger.info("param : {}", param.toString());
        HashMap<String,Object> result = new HashMap<>();
        try {
            mapper.LikeAdd(param);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;

    }

    public HashMap<String,Object>likeDel(HashMap<String,Object> param) {
        logger.info("param : {}", param.toString());
        HashMap<String,Object> result = new HashMap<>();
        try {
            mapper.LikeDel(param);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;

    }


    public HashMap<String,Object>commentAdd(FwBoardComment param) {
        logger.info("param : {}", param.toString());
        HashMap<String,Object> result = new HashMap<>();
        try {
            fwBoardCommentRepository.save(param);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;

    }

    public HashMap<String,Object>commentList(HashMap<String,Object> param) {
        logger.info("param : {}", param.toString());
        HashMap<String,Object> result = new HashMap<>();
        try {
            long strId = (Long) param.get("boardId");
            long strBdId = (Long) param.get("boardDtId");
            logger.info("param2 : {}", strId);
            long boardId = Long.parseLong(String.valueOf(strId));
            logger.info("param3 : {}", boardId);
            long boardDtId = Long.parseLong(String.valueOf(strBdId));
            logger.info("param3 : {}", boardDtId);
             List<FwBoardComment>  list =  fwBoardCommentRepository.findByBoardIdAndBoardDtIdOrderByFrstRgstDttmDesc(boardId , boardDtId );
            result.put("data",list);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;

    }

    public HashMap<String,Object>commentDel(FwBoardComment param) {
        logger.info("param : {}", param.toString());
        HashMap<String,Object> result = new HashMap<>();
        try {
            fwBoardCommentRepository.delete(param);
            result.put("message","SUCCESS");
        }catch (Exception e){
            result.put("message","FAIL");
            e.printStackTrace();
        }
        return result;

    }

    public List<CHashMap> getNoticeList(HashMap<String,Object> param) {
        logger.info("param : {}", param.toString());
        try {
            return boardMapper.selectNotice3LimitList(param);
        }catch (Exception e){
            return null;
        }
    }

}
