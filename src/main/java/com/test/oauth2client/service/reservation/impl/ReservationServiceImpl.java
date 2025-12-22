package com.test.oauth2client.service.reservation.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.test.oauth2client.dto.ReservationDTO;
import com.test.oauth2client.mapper.ReservationMapper;
import com.test.oauth2client.service.reservation.ReservationService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService{
	
	
	private final ReservationMapper reservationMapper;
	
	@Override
	public boolean insertReservation(ReservationDTO reservationDTO) {
		
		return reservationMapper.insertReservation(reservationDTO);
	}
}
