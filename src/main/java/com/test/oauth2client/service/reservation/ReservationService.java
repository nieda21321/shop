package com.test.oauth2client.service.reservation;

import com.test.oauth2client.dto.ReservationDTO;

public interface ReservationService {

	// 예약 처리
	boolean insertReservation(ReservationDTO reservationDTO);
}
