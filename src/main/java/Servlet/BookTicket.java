/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlet;

import connect.DBconnect;
import connect.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Admin
 */
@WebServlet(name = "BookTicket", urlPatterns = {"/BookTicket"})
public class BookTicket extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet BookTicket</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet BookTicket at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession();
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("SignIn.jsp");
        return;
    }

    int userId = user.getId();
    String showtimeIdStr = request.getParameter("showtimeId");
    String selectedSeatsStr = request.getParameter("selectedSeats");

    if (showtimeIdStr == null || selectedSeatsStr == null || selectedSeatsStr.isEmpty()) {
        response.sendRedirect("Home.jsp");
        return;
    }

    int showtimeId = Integer.parseInt(showtimeIdStr);
    String[] seatNumbers = selectedSeatsStr.split(",");
    List<Integer> ticketIds = new ArrayList<>();
    List<String> failedSeats = new ArrayList<>();

    try (Connection conn = DBconnect.getConnection()) {
        conn.setAutoCommit(false); // bắt đầu transaction

        for (String seatNumber : seatNumbers) {
            seatNumber = seatNumber.trim();
            if (seatNumber.isEmpty()) continue;

            // Lấy seat_id theo seat_number
            String seatQuery = "SELECT id FROM seats WHERE seat_number = ?";
            PreparedStatement psSeat = conn.prepareStatement(seatQuery);
            psSeat.setString(1, seatNumber);
            ResultSet rsSeat = psSeat.executeQuery();

            if (!rsSeat.next()) continue;
            int seatId = rsSeat.getInt("id");

            // Kiểm tra ghế đã được đặt chưa
            String checkSql = "SELECT COUNT(*) FROM tickets WHERE seat_id = ? AND showtime_id = ? AND status != 'CANCELLED'";
            PreparedStatement psCheck = conn.prepareStatement(checkSql);
            psCheck.setInt(1, seatId);
            psCheck.setInt(2, showtimeId);
            ResultSet rsCheck = psCheck.executeQuery();
            rsCheck.next();
            int count = rsCheck.getInt(1);

            if (count > 0) {
                failedSeats.add(seatNumber);
                continue; // bỏ qua ghế này, xử lý các ghế khác
            }

            // Thêm vé mới
            String insertSql = "INSERT INTO tickets (user_id, showtime_id, seat_id, booking_time, status) VALUES (?, ?, ?, NOW(), 'BOOKED')";
            PreparedStatement psInsert = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
            psInsert.setInt(1, userId);
            psInsert.setInt(2, showtimeId);
            psInsert.setInt(3, seatId);
            psInsert.executeUpdate();

            ResultSet rsKeys = psInsert.getGeneratedKeys();
            if (rsKeys.next()) {
                ticketIds.add(rsKeys.getInt(1));
            }
        }

        conn.commit();

        if (!failedSeats.isEmpty()) {
            // Có ghế đã bị đặt, báo lỗi
            String errorMsg = "⚠️ Các ghế sau đã được đặt: " + String.join(", ", failedSeats);
            request.setAttribute("message", errorMsg);
            request.getRequestDispatcher("SelectSeats.jsp?showtimeId=" + showtimeId).forward(request, response);
            return;
        }

        // Không có lỗi → chuyển sang Payment.jsp
        String ticketIdParam = ticketIds.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        response.sendRedirect("Payment.jsp?ticketIds=" + ticketIdParam);

    } catch (Exception e) {
        e.printStackTrace();
        request.setAttribute("message", "❌ Có lỗi xảy ra, vui lòng thử lại.");
        request.getRequestDispatcher("SelectSeats.jsp?showtimeId=" + showtimeIdStr).forward(request, response);
    }
}



    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
