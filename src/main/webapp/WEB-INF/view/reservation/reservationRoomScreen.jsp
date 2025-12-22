<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>테이블 예약</title>

<!-- Bootstrap -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>

<style>
    .card-container {
        display: grid;
        grid-template-columns: repeat(5, 1fr);
        gap: 15px;
    }

    .room-card {
        border-radius: 8px;
        padding: 15px;
        text-align: center;
        color: white;
        cursor: pointer;
    }

    .available { background-color: #28a745; }
    .unavailable { background-color: #dc3545; cursor: not-allowed; }

    .room-name { font-size: 18px; font-weight: bold; }
</style>
</head>

<body class="p-4">

<h3>🍽️ 테이블 예약</h3>

<input type="hidden" id="loginUsername" value="${loginUsername}">
<input type="hidden" id="loginRole" value="${loginRole}">

<!-- 날짜 / 시간대 -->
<div class="mb-3">
    예약 날짜:
    <input type="date" id="filterDate" value="${reservationDate}">

    시간대:
    <select id="filterOption">
        <option value="오전" <c:if test="${reservationOption == '오전'}">selected</c:if>>오전</option>
        <option value="오후" <c:if test="${reservationOption == '오후'}">selected</c:if>>오후</option>
    </select>

    <button class="btn btn-primary ml-2" onclick="searchRooms()">조회</button>
</div>

<!-- 카드 영역 -->
<div class="card-container">
<c:forEach var="room" items="${roomList}">
    <c:choose>
        <c:when test="${room.reservationNo == null}">
            <div class="room-card available"
                 id="room-${room.roomNo}"
                 onclick="onRoomCardClick(${room.roomNo}, '${room.roomName}', true)">
                <div class="room-name">${room.roomName}</div>
                <div>예약 가능</div>
            </div>
        </c:when>
        <c:otherwise>
            <div class="room-card unavailable"
                 onclick="onRoomCardClick(${room.roomNo}, '${room.roomName}', false)">
                <div class="room-name">${room.roomName}</div>
                <div>예약 불가 (${room.reservationOption})</div>
            </div>
        </c:otherwise>
    </c:choose>
</c:forEach>
</div>

<!-- ================= 예약 상세 모달 ================= -->
<div class="modal fade" id="detailModal">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h5>예약 상세</h5>
        <button class="close" data-dismiss="modal">×</button>
      </div>
      <div class="modal-body">
        <p>방 이름: <span id="dRoomName"></span></p>
        <p>예약 날짜: <span id="dDate"></span></p>
        <p>시간대: <span id="dOption"></span></p>
        <p>인원: <span id="dCount"></span></p>
        <p>예약자: <span id="dId"></span></p>
      </div>
    </div>
  </div>
</div>

<!-- ================= 예약 등록 모달 ================= -->
<div class="modal fade" id="insertModal">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h5>예약 등록</h5>
        <button class="close" data-dismiss="modal">×</button>
      </div>

      <div class="modal-body">
        <input type="hidden" id="roomNo">

        방 이름
        <input type="text" id="roomName" class="form-control" readonly>

        예약 날짜
        <input type="date" id="reservationDate" class="form-control">

        시간대
        <select id="reservationOption" class="form-control">
            <option value="오전">오전</option>
            <option value="오후">오후</option>
        </select>

        예약 인원
        <select id="reservationCount" class="form-control"></select>
      </div>

      <div class="modal-footer">
        <button class="btn btn-success" onclick="submitReservation()">등록</button>
        <button class="btn btn-secondary" data-dismiss="modal">닫기</button>
      </div>
    </div>
  </div>
</div>

<script>

function searchRooms() {
    const date = $('#filterDate').val();
    const option = $('#filterOption').val();

    if (!date) {
        alert('예약 날짜를 선택해주세요.');
        return;
    }

    // Ajax 대신 페이지 자체를 해당 파라미터로 이동시킵니다.
    location.href = '/reservationRoomScreen?reservationDate=' + date + '&reservationOption=' + option;
}

</script>

<script>
/* 🔥 과거 날짜 선택 방지 */
$(function () {
    const today = new Date().toISOString().split('T')[0];
    $('#filterDate, #reservationDate').attr('min', today);
});

/* 카드 클릭 분기 */
function onRoomCardClick(roomNo, roomName, isAvailable) {
    const date = $('#filterDate').val();
    const option = $('#filterOption').val();

    if (!date) {
        alert('예약 날짜를 선택해주세요.');
        return;
    }

    if (isAvailable) {
        openInsertModal(roomNo, roomName, date, option);
    } else {
        openDetailModal(roomNo);
    }
}

/* 예약 상세 */
function openDetailModal(roomNo) {
    $.get('/reservationDetail', { roomNo }, function(data) {
        $('#dRoomName').text(data.roomName);
        $('#dDate').text(data.reservationDate);
        $('#dOption').text(data.reservationOption);
        $('#dCount').text(data.reservationCount + ' / ' + data.roomLimit);
        $('#dId').text(data.reservationId);
        $('#detailModal').modal('show');
    });
}

/* 예약 등록 */
function openInsertModal(roomNo, roomName, date, option) {
    $('#roomNo').val(roomNo);
    $('#roomName').val(roomName);
    $('#reservationDate').val(date);
    $('#reservationOption').val(option);

    $.get('/reservationInsertScreen', { roomNo }, function(list) {
        $('#reservationCount').empty();
        $.each(list, function(i, v) {
        	$('#reservationCount').append('<option value="' + v + '">' + v + '명</option>');
        });
        $('#insertModal').modal('show');
    });
}

/* 등록 처리 + 🔥 카드 색상 즉시 변경 */
function submitReservation() {
    const data = {
        roomNo: $('#roomNo').val(),
        reservationDate: $('#reservationDate').val(),
        reservationOption: $('#reservationOption').val(),
        reservationCount: $('#reservationCount').val(),
        reservationId: $('#loginUsername').val(),
        provider: $('#loginRole').val()
    };

    $.ajax({
        url: '/reservationInsert',
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(data),
        success: function(res) {
            alert(res.message);
            $('#insertModal').modal('hide');

            const card = $('#room-' + data.roomNo);
            card.removeClass('available').addClass('unavailable');
            card.html(
            	    '<div class="room-name">' + $('#roomName').val() + '</div>' +
            	    '<div>예약 불가 (' + data.reservationOption + ')</div>'
            	);
        },
        error: function(xhr) {
            alert(xhr.responseJSON.message);
        }
    });
}
</script>

</body>
</html>
