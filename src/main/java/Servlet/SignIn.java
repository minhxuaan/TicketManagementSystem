/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlet;

import java.sql.PreparedStatement;
import connect.DBconnect;
import connect.HashPassword;
import connect.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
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
@WebServlet(name = "SignIn", urlPatterns = {"/SignIn"})
public class SignIn extends HttpServlet {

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
            out.println("<title>Servlet SignIn</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet SignIn at " + request.getContextPath() + "</h1>");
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
        //processRequest(request, response);
        request.getRequestDispatcher("SignIn.jsp").forward(request, response);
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
        //processRequest(request, response);
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String select = request.getParameter("role");
        
        HttpSession session = request.getSession();
        Connection conn = null;
        try{
            conn = DBconnect.getConnection();
            String sql = "SELECT * FROM users WHERE username = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()){
                int userId = rs.getInt("id");
                String hashedPassword = rs.getString("password");
                String role = rs.getString("role");
                
                if(HashPassword.checkPassword(password, hashedPassword)){
                    if((select.equalsIgnoreCase("Admin") && role.equals("ADMIN")) ||
                            (select.equalsIgnoreCase("User") && role.equals("USER"))){
                        //tao doi tuong luu vao session
                        User user = new User();
                        user.setId(userId);
                        user.setUsername(username);
                        user.setFullName(rs.getString("full_name"));
                        user.setEmail(rs.getString("email"));
                        user.setRole(role);
                        user.setCreateAt(rs.getTimestamp("created_at"));
                        
                        session.setAttribute("user", user);
                        session.setAttribute("userID", userId);
                        session.setAttribute("username", username);
                        session.setAttribute("role", role);
                        
                        // Nếu có redirectAfterLogin trong session (ví dụ user bị chặn ở BookTicket.jsp)
                        String redirectURL = (String) session.getAttribute("redirectAfterLogin");
                        if (redirectURL != null) {
                            session.removeAttribute("redirectAfterLogin");
                            response.sendRedirect(redirectURL);
                            return;
                        }

                        
                        if(role.equals("ADMIN")) response.sendRedirect("AdminDashboardServlet");
                        else response.sendRedirect("Home.jsp");
                        return;
                    }
                }
            }
            request.setAttribute("error", "Wrong account, password or role!");
            request.getRequestDispatcher("SignIn.jsp").forward(request, response);
        }
        catch (Exception e){
            e.printStackTrace();
            request.setAttribute("error", "Error");
            request.getRequestDispatcher("SignIn.jsp").forward(request, response);
        }
        finally{
            DBconnect.closeConnection(conn);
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
