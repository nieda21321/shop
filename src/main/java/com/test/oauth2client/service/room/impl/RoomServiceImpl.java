package com.test.oauth2client.service.room.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.test.oauth2client.dto.ReservationDTO;
import com.test.oauth2client.dto.RoomDTO;
import com.test.oauth2client.mapper.RoomMapper;
import com.test.oauth2client.service.room.RoomService;

import lombok.RequiredArgsConstructor;


@Service
@Transactional
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService{
	
	private final RoomMapper roomMapper;
	
	@Override
	public List<RoomDTO> selectAllRoom(String reservationDate, String reservationOption) {
		
		return roomMapper.selectAllRoom(reservationDate, reservationOption);
	}

	@Override
	public ReservationDTO selectOneRoom(Integer roomNO) {

		return roomMapper.selectOneRoom(roomNO);
	}

	@Override
	public Integer selectRoomLimit(Integer roomNo) {
		
		return roomMapper.selectRoomLimit(roomNo);
	}
}
