/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlet;

import connect.DBconnect;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import connect.PaymentDAO;
import connect.Payment;
import connect.TicketDAO;
import connect.Ticket;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


/**
 *
 * @author Admin
 */
@WebServlet(name = "PaymentServlet", urlPatterns = {"/PaymentServlet"})
public class PaymentServlet extends HttpServlet {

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
            out.println("<title>Servlet Payment</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Payment at " + request.getContextPath() + "</h1>");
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

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // ✅ Lấy tham số từ form
        String ticketIdsParam = request.getParameter("ticketIds");
        String method = request.getParameter("method");

        if (ticketIdsParam == null || method == null || ticketIdsParam.trim().isEmpty()) {
            request.setAttribute("message", "Thiếu thông tin thanh toán!");
            request.getRequestDispatcher("Home.jsp").forward(request, response);
            return;
        }

        String[] ticketIdsStr = ticketIdsParam.split(",");

        PaymentDAO paymentDAO = new PaymentDAO();
        TicketDAO ticketDAO = new TicketDAO();

        List<String> paymentIds = new ArrayList<>();

        try (Connection conn = DBconnect.getConnection()) {
            conn.setAutoCommit(false);

            for (String idStr : ticketIdsStr) {
                if (idStr == null || idStr.trim().isEmpty()) continue;

                int ticketId = Integer.parseInt(idStr.trim());
                Ticket ticket = ticketDAO.getTicketById(ticketId);

                if (ticket == null) continue;

                // Lấy giá vé 
                BigDecimal amount = ticketDAO.getSeatPriceByTicketId(ticketId);

                // Sinh mã giao dịch
                String transactionCode = method.equalsIgnoreCase("CASH")
                        ? "CASH-" + System.currentTimeMillis()
                        : UUID.randomUUID().toString().substring(0, 10).toUpperCase();

                // Chuẩn bị Payment object
                Payment payment = new Payment();
                payment.setTicketId(ticketId);
                payment.setAmount(amount);
                payment.setMethod(method);
                payment.setTransactionCode(transactionCode);
                payment.setMethodDetail(method.equalsIgnoreCase("CASH")
                        ? "Thanh toán tiền mặt tại quầy"
                        : "Thanh toán qua " + method);

                // ✅ Lưu payment vào DB
                int paymentId = paymentDAO.addPayment(payment);
                paymentIds.add(String.valueOf(paymentId));

                // ✅ Nếu là thanh toán tiền mặt thì đánh dấu luôn
                if (method.equalsIgnoreCase("CASH")) {
                    try (PreparedStatement ps1 = conn.prepareStatement(
                            "UPDATE tickets SET status = 'PAID' WHERE id = ?")) {
                        ps1.setInt(1, ticketId);
                        ps1.executeUpdate();
                    }

                    try (PreparedStatement ps2 = conn.prepareStatement(
                            "UPDATE payments SET paid_at = NOW() WHERE id = ?")) {
                        ps2.setInt(1, paymentId);
                        ps2.executeUpdate();
                    }
                }
            }

            conn.commit();

            // ✅ Điều hướng theo phương thức thanh toán
            String joinedIds = String.join(",", paymentIds);
            if (method.equalsIgnoreCase("CASH")) {
                response.sendRedirect("Invoice.jsp?paymentIds=" + joinedIds);
            } else {
                response.sendRedirect("PaymentGateway.jsp?paymentIds=" + joinedIds);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "❌ Thanh toán thất bại, vui lòng thử lại.");
            request.getRequestDispatcher("Payment.jsp").forward(request, response);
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
