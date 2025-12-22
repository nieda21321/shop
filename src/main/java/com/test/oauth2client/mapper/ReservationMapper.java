package com.test.oauth2client.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.test.oauth2client.dto.ReservationDTO;

@Mapper
public interface ReservationMapper {

	// 시간대 셀렉박스 
	// 따로 테이블이 생성안되있음 AM, PM 뷰단에서 그냥 넣어줘야할듯
	// List<ReservationDTO> selectReservationOptionList();
	
	// 예약 처리
	boolean insertReservation(ReservationDTO reservationDTO);
}
