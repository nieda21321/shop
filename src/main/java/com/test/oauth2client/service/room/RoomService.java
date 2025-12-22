package com.test.oauth2client.service.room;

import java.util.List;

import com.test.oauth2client.dto.ReservationDTO;
import com.test.oauth2client.dto.RoomDTO;

public interface RoomService {
	
	// 전체 리스트 표출
	List<RoomDTO> selectAllRoom(String reservationDate, String reservationOption);
	
	// 예약이 되었을때 상세정보 표출
	ReservationDTO selectOneRoom(Integer roomNO);
	
	// 방인원 제한 확인
	Integer selectRoomLimit(Integer roomNo);
}
