package com.test.oauth2client.dto;

import java.time.LocalDate;

import org.apache.ibatis.type.Alias;

import lombok.Data;

@Data
@Alias("RoomDTO")
public class RoomDTO {
	
	private Integer roomNo;
	private String roomName;
	private Integer roomLimit;
	
	// 예약 가능 여부
	private Integer reservationNo;
	private String reservationOption;
	private LocalDate reservationDate;
}
