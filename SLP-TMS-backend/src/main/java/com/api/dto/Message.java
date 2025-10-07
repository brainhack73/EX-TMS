package com.api.dto;

import com.api.framework.entity.FwAttach;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class Message {
	
	private StatusEnum status;
	private String message;
	private Object data;
	private List<FwAttach> files;
	
	public Message() {
		this.status = StatusEnum.BAD_REQUEST;
		this.data = null;
		this.message = null;
	}
}