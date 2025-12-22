package com.test.oauth2client.controller.room;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.test.oauth2client.dto.RoomDTO;
import com.test.oauth2client.service.room.RoomService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class RoomController {
	
	private final RoomService roomService;

	// 예약 테이블 목록화면
	// 만약 b.reservation_no 가 null 값이면 예약불가 처리
	@GetMapping("/reservationRoomScreen")
	public String reservationScreen(
			@RequestParam(required = false) String reservationDate,
			@RequestParam(required = false) String reservationOption,
		    Model model) {
		
		// reservationDate가 없으면 오늘 날짜 사용
	    if (reservationDate == null || reservationDate.isEmpty()) {
	    
	    	// yyyy-MM-dd 형식
	    	reservationDate = LocalDate.now().toString(); 
	    }

	    // reservationOption이 없으면 기본값 "오전"
	    if (reservationOption == null || reservationOption.isEmpty()) {
	        
	    	reservationOption = "오전";
	    }
		
		
		List<RoomDTO> roomList = roomService.selectAllRoom(reservationDate, reservationOption);

		model.addAttribute("roomList", roomList);
		model.addAttribute("reservationDate", reservationDate);
	    model.addAttribute("reservationOption", reservationOption); 
		
		return "reservation/reservationRoomScreen";
	}
	
}
