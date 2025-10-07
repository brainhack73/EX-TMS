package com.api.framework.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.dto.FwBoardDtDto;
import com.api.framework.entity.*;
import com.api.framework.service.BoardMgtService;
import com.api.framework.service.BoardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import com.api.framework.dto.BoardListRequestDto;
import com.api.framework.dto.BoardItemRequestDto;
import com.api.framework.dto.BoardItemDeleteRequestDto;
import com.api.framework.dto.BoardViewCntUpdateRequestDto;
import com.api.framework.dto.BoardLikeRequestDto;
import com.api.framework.dto.BoardLikeDeleteRequestDto;
import com.api.framework.dto.BoardCommentAddRequestDto;
import com.api.framework.entity.FwBoardComment;
import com.api.framework.dto.BoardCommentListRequestDto;
import com.api.framework.dto.BoardCommentDeleteRequestDto;

@RestController
@RequestMapping("/board/dt")
public class BoardController {

    @Autowired
    BoardService service;

    Logger logger = LoggerFactory.getLogger(com.api.framework.controller.BoardController.class);


    @PostMapping("/list")
    public ResponseEntity<Object> selectBoardList(@RequestBody @Valid BoardListRequestDto param, Authentication auth) {
        Message message = new Message();
        try {
            String userId = auth.getName();
            param.setUserId(userId);
            HashMap<String,Object> result = service.selectBoardList(param);
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }


    @PostMapping("/item")
    public ResponseEntity<Object> selectBoardItem(@Valid @RequestBody BoardItemRequestDto param) {
        Message message = new Message();
        try {
            FwBoardDt entity = new FwBoardDt();
            entity.setId(param.getId());
            HashMap<String,Object> result = service.selectBoardItem(entity);
            logger.info("########## result : {}", result);
            if(result.containsKey("files")) {
                List<FwAttach> fwAttachList = (List<FwAttach>) result.get("files");
                message.setFiles(fwAttachList);
            }
            message.setData(result.get("data"));

            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/item/save")
    public ResponseEntity<Object> saveBoardItem(@Valid @ModelAttribute FwBoardDtDto dto, Authentication auth) {
        Message message = new Message();
        try {
            HashMap<String,Object> result = service.saveBoardItem(dto, auth);
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }




    @PostMapping("/item/del")
    public ResponseEntity<Object> deleteBoardItem(@Valid @RequestBody BoardItemDeleteRequestDto param) {
        Message message = new Message();
        try {
            FwBoardDt entity = new FwBoardDt();
            entity.setId(param.getId());
            HashMap<String,Object> result = service.deleteBoardItem(entity);
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/item/viewCnt")
    public ResponseEntity<Object> viewCntUpate(@Valid @RequestBody BoardViewCntUpdateRequestDto param) {
        Message message = new Message();
        try {
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("id", param.getId());
            HashMap<String,Object> result = service.viewCntUpate(paramMap);
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }


    @PostMapping("/item/like/add")
    public ResponseEntity<Object> likeAdd(@Valid @RequestBody BoardLikeRequestDto param) {
        Message message = new Message();
        try {
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("boardId", param.getBoardId());
            paramMap.put("boardDtId", param.getBoardDtId());
            paramMap.put("userId", param.getUserId());
            HashMap<String,Object> result = service.likeAdd(paramMap);
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/item/like/del")
    public ResponseEntity<Object> likeDel(@Valid @RequestBody BoardLikeDeleteRequestDto param) {
        Message message = new Message();
        try {
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("boardId", param.getBoardId());
            paramMap.put("boardDtId", param.getBoardDtId());
            paramMap.put("userId", param.getUserId());
            HashMap<String,Object> result = service.likeDel(paramMap);
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }



    @PostMapping("/comment/list")
    public ResponseEntity<Object> commentList(@Valid @RequestBody BoardCommentListRequestDto param) {
        Message message = new Message();
        try {
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("boardId", param.getBoardId());
            paramMap.put("boardDtId", param.getBoardDtId());
            HashMap<String,Object> result = service.commentList(paramMap);
            message.setStatus(StatusEnum.OK);
            message.setData(result.get("data"));
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/item/comment/add")
    public ResponseEntity<Object> commentAdd(@Valid @RequestBody BoardCommentAddRequestDto param) {
        Message message = new Message();
        try {
            FwBoardComment entity = new FwBoardComment();
            entity.setUserId(param.getUserId());
            entity.setBoardId(param.getBoardId());
            entity.setBoardDtId(param.getBoardDtId());
            entity.setComment(param.getComment());
            HashMap<String,Object> result = service.commentAdd(entity);
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/item/comment/del")
    public ResponseEntity<Object> commentDel(@Valid @RequestBody BoardCommentDeleteRequestDto param) {
        Message message = new Message();
        try {
            FwBoardComment entity = new FwBoardComment();
            entity.setId(param.getId());
            HashMap<String,Object> result = service.commentDel(entity);
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }


}

