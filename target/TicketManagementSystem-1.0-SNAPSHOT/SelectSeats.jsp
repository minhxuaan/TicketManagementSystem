<%@page import="connect.Showtime"%>
<%@page import="connect.ShowtimeDAO"%>
<%@ page import="connect.SeatDAO" %>
<%@ page import="connect.Seat" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    int showtimeId = Integer.parseInt(request.getParameter("showtimeId"));
    ShowtimeDAO showtimeDAO = new ShowtimeDAO();
    Showtime showtime = showtimeDAO.getShowtimeById(showtimeId); 
    
    int roomId = showtime.getRoomId(); 
    SeatDAO seatDAO = new SeatDAO();
    List<Seat> seatList = seatDAO.getSeatsByRoomId(roomId);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Select Seats</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
    /* Cố định kích thước ghế và ngăn layout bị thay đổi */
    .seat-btn {
        width: 60px;          /* cố định chiều ngang */
        height: 40px;         /* cố định chiều cao */
        margin: 6px;          /* khoảng cách giữa các ghế */
        transition: all 0.15s ease-in-out;
        font-weight: bold;
        border: 2px solid transparent; /* tránh nhảy layout khi border thay đổi */
        box-sizing: border-box; /* giúp kích thước ổn định */
    }

    .seat-btn.selected {
        border: 3px solid #2b8cff !important;
        transform: scale(1.05); /* phóng nhẹ khi chọn */
        opacity: 0.9;
    }

    /* Dùng grid layout để giữ ghế cố định vị trí */
    .seat-grid {
        display: grid;
        grid-template-columns: repeat(auto-fill, 60px); /* mỗi cột 1 ghế */
        gap: 8px; /* khoảng cách giữa các ghế */
        justify-content: center;
    }
</style>


</head>

<body class="bg-light">
<jsp:include page="Header.jsp"/>

<div class="container mt-5 pt-5">
    <h2 class="text-center mb-4">Select Your Seats</h2>

    <div class="d-flex justify-content-center mb-3">
        <span class="badge bg-success me-2">Normal - 80,000 VND</span>
        <span class="badge bg-warning text-dark me-2">VIP - 180,000 VND</span>
        <span class="badge bg-danger">Couple - 300,000 VND</span>
    </div>

    <form action="BookTicket" method="post">
        <input type="hidden" name="showtimeId" value="<%= showtimeId %>">
        <div class="seat-grid mx-auto mb-4">
            <% for (Seat s : seatList) {
                String colorClass = "";
                if ("NORMAL".equals(s.getSeatType())) colorClass = "btn-success";
                else if ("VIP".equals(s.getSeatType())) colorClass = "btn-warning";
                else if ("COUPLE".equals(s.getSeatType())) colorClass = "btn-danger";
            %>
                <button type="button" class="btn <%= colorClass %> m-2 seat-btn" 
                        data-seat="<%= s.getSeatNumber() %>" 
                        data-price="<%= s.getPrice() %>">
                    <%= s.getSeatNumber() %>
                </button>
            <% } %>
        </div>

        <div class="mt-3 text-center">
            <h5 id="totalPrice">Total: 0 VND</h5>
            <input type="hidden" name="selectedSeats" id="selectedSeats">
            <button type="submit" class="btn btn-success mt-2">Confirm Booking</button>
        </div>

    </form>
</div>

<script>
(function(){
  // Đợi trang load xong
  window.addEventListener('load', function () {
    // Bỏ các listener cũ (nếu có)
    const seatNodes = Array.from(document.querySelectorAll('.seat-btn'));
    seatNodes.forEach(btn => {
      const clone = btn.cloneNode(true);
      btn.parentNode.replaceChild(clone, btn);
    });

    // Lấy lại danh sách ghế và phần hiển thị tổng
    const seats = Array.from(document.querySelectorAll('.seat-btn'));
    const selectedSeatsInput = document.getElementById('selectedSeats');
    const totalPriceDisplay = document.getElementById('totalPrice');

    let total = 0;
    const selectedSeats = [];

    console.log('✅ Script đã load, tìm thấy', seats.length, 'ghế');
    console.log('totalPriceDisplay =', totalPriceDisplay);

    function parsePrice(val) {
      if (!val) return NaN;
      const clean = String(val).replace(/[^\d.-]/g, '');
      return clean === '' ? NaN : Number(clean);
    }

    seats.forEach(function(seat) {
      seat.addEventListener('click', function () {
        const seatNumber = seat.dataset.seat;
        const rawPrice = seat.dataset.price;
        const seatPrice = parsePrice(rawPrice);

        console.log('[DBG] rawPrice =', rawPrice);
        console.log('[DBG] seatPrice =', seatPrice);
        console.log('[DBG] total trước khi click =', total);

        if (isNaN(seatPrice)) {
          console.error('⚠️ seatPrice là NaN cho', seatNumber);
          return;
        }

        if (seat.classList.contains('selected')) {
          seat.classList.remove('selected');
          total -= seatPrice;
          const idx = selectedSeats.indexOf(seatNumber);
          if (idx !== -1) selectedSeats.splice(idx, 1);
          seat.style.outline = '';
        } else {
          seat.classList.add('selected');
          seat.style.outline = '3px solid #2b8cff';
          total += seatPrice;
          selectedSeats.push(seatNumber);
        }

        if (!isFinite(total) || total < 0) total = 0;

        // Cập nhật giao diện
        selectedSeatsInput.value = selectedSeats.join(',');
        totalPriceDisplay.textContent = 'Total: ' + total.toLocaleString('vi-VN') + ' VND';

        console.log(`[FINAL] Seat: ${seatNumber} | Price: ${seatPrice} | Total now: ${total}`);
      });
    });
  });
})();
</script>


</body>
</html>
