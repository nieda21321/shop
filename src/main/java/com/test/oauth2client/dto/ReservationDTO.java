package com.test.oauth2client.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.apache.ibatis.type.Alias;

import lombok.Data;

@Data
@Alias("ReservationDTO")
public class ReservationDTO {
	
	private Integer reservationNo;
	private Integer roomNo;
	private LocalDate reservationDate;;
	private String reservationOption;
	private String reservationId;
	private Integer reservationCount;
	private String provider;
	private LocalDateTime createdate;
	private String createdateStr;  // 포맷된 문자열용
	private LocalDateTime updatedate;
	private String updatedateStr;  // 포맷된 문자열용
	
	// 그냥 합치는게 좋을 거 같다
	private String roomName;
	private Integer roomLimit;
}
