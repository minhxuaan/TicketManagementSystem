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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Admin
 */
@WebServlet(name = "MobileConfirm", urlPatterns = {"/MobileConfirm"})
public class MobileConfirm extends HttpServlet {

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
            out.println("<title>Servlet MobileConfirm</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MobileConfirm at " + request.getContextPath() + "</h1>");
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
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String paymentIdsParam = req.getParameter("paymentIds");
if (paymentIdsParam == null) {
    resp.getWriter().println("No paymentIds");
    return;
}

String[] idArr = paymentIdsParam.split(",");

try (Connection conn = DBconnect.getConnection()) {
    conn.setAutoCommit(false);

    for (String pidStr : idArr) {
        int paymentId = Integer.parseInt(pidStr.trim());

        String upd = "UPDATE payments SET paid_at = NOW() WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(upd);
        ps.setInt(1, paymentId);
        ps.executeUpdate();

        String q = "SELECT ticket_id FROM payments WHERE id = ?";
        PreparedStatement ps2 = conn.prepareStatement(q);
        ps2.setInt(1, paymentId);
        ResultSet r = ps2.executeQuery();

        if (r.next()) {
            int ticketId = r.getInt("ticket_id");
            String u2 = "UPDATE tickets SET status='PAID' WHERE id = ?";
            PreparedStatement ps3 = conn.prepareStatement(u2);
            ps3.setInt(1, ticketId);
            ps3.executeUpdate();
        }
    }

    conn.commit();

    resp.setContentType("text/html;charset=UTF-8");
    resp.getWriter().println("<h3>✅ All payments confirmed. You can return to web.</h3>");
}       catch (SQLException ex) {
            Logger.getLogger(MobileConfirm.class.getName()).log(Level.SEVERE, null, ex);
        }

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
        processRequest(request, response);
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
