package com.test.oauth2client.dto;

import java.time.LocalDateTime;

import org.apache.ibatis.type.Alias;

import lombok.Data;

@Data
@Alias("PayDTO")
public class PayDTO {
	
	private Integer payNo;
	private Integer reservationNo;
	private Integer amount;
	private String payMethod;
	private LocalDateTime createdate;
	private String createdateStr;  // 포맷된 문자열용
}
