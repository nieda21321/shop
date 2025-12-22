package com.test.oauth2client.controller.reservation;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.test.oauth2client.dto.ReservationDTO;
import com.test.oauth2client.service.reservation.ReservationService;
import com.test.oauth2client.service.room.RoomService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
@RequiredArgsConstructor
public class ReservationController {
	
	private final ReservationService reservationService;
	private final RoomService roomService;
	
	// 예약 테이블 세부정보화면
	@GetMapping("/reservationDetail")
	@ResponseBody
	public ReservationDTO reservationDetail(@RequestParam Integer roomNo) {
		
		ReservationDTO roomReservationDetail = roomService.selectOneRoom(roomNo);
		
		return roomReservationDetail;
	}
	

	// 예약 테이블 등록 화면
	@GetMapping("/reservationInsertScreen")
	@ResponseBody
	public List<Integer> ReservationScreen(@RequestParam Integer roomNo, Model model) {
		
		// 예약인원 처리필요
		Integer limitPerson = roomService.selectRoomLimit(roomNo);
		List<Integer> limitPerList = new ArrayList<>();
		
		for ( int i = 1; i < limitPerson; i++ ) {
			
			limitPerList.add(i);
		}
		
		return limitPerList;
	}
	
	// 예약 처리
	@PostMapping("/reservationInsert")
	public ResponseEntity<Map<String, Object>> reservationInsert(@RequestBody ReservationDTO reservationDTO) {
		
		Map<String, Object> response = new HashMap<>();
		
		// 날짜 검증 필요
		LocalDate reservationDate = reservationDTO.getReservationDate();
		LocalDate today = LocalDate.now();

		if (reservationDate.isBefore(today)) {
			
		    response.put("success", false);
		    response.put("message", "과거 날짜는 예약할 수 없습니다.");
		    return ResponseEntity.badRequest().body(response);
		}
	    
	    boolean result = reservationService.insertReservation(reservationDTO);

	    if (result) {
	    	
	        response.put("success", true);
	        response.put("message", "예약이 성공적으로 등록되었습니다.");
	        return ResponseEntity.ok(response);
	    } else {
	    	
	        response.put("success", false);
	        response.put("message", "예약 등록에 실패했습니다.");
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                             .body(response);
	    }
	}
}
