package com.test.oauth2client.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.test.oauth2client.dto.ReservationDTO;
import com.test.oauth2client.dto.RoomDTO;

@Mapper
public interface RoomMapper {
	
	// 전체 리스트 표출
	List<RoomDTO> selectAllRoom(@Param(value = "reservationDate") String reservationDate, 
			@Param(value = "reservationOption") String reservationOption);
	
	// 예약이 되었을때 상세정보 표출
	ReservationDTO selectOneRoom(Integer roomNO);
	
	// 방인원 제한 확인
	Integer selectRoomLimit(Integer roomNo);
}
