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
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;


/**
 *
 * @author Admin
 */
@WebServlet(name = "CheckPayments", urlPatterns = {"/CheckPayments"})
public class CheckPayments extends HttpServlet {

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
            out.println("<title>Servlet CheckPayments</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CheckPayments at " + request.getContextPath() + "</h1>");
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

        String paymentIdsParam = request.getParameter("paymentIds");
        if (paymentIdsParam == null) {
            response.setStatus(400);
            return;
        }

        String[] arr = paymentIdsParam.split(",");
        Set<String> paid = new HashSet<>();

        try (Connection conn = DBconnect.getConnection()) {
            String sql = "SELECT id FROM payments WHERE id IN (" +
                    Arrays.stream(arr).map(s -> "?").collect(Collectors.joining(",")) +
                    ") AND paid_at IS NOT NULL";

            PreparedStatement ps = conn.prepareStatement(sql);
            for (int i = 0; i < arr.length; i++) {
                ps.setString(i + 1, arr[i].trim());
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                paid.add(String.valueOf(rs.getInt("id")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        boolean allPaid = paid.size() == arr.length;

        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().print(
    "{\"paid\":" + allPaid + ",\"paidIds\":" + new Gson().toJson(paid) + "}"
);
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
