/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlet;

import connect.Movie;
import connect.MovieDAO;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Paths;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

/**
 *
 * @author Admin
 */
@WebServlet(name = "AddMovieServlet", urlPatterns = {"/AddMovieServlet"})
@MultipartConfig
public class AddMovieServlet extends HttpServlet {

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
            out.println("<title>Servlet AddMovieServlet</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AddMovieServlet at " + request.getContextPath() + "</h1>");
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
        //processRequest(request, response);
        // Lấy các input text bằng getPart (vì enctype=multipart/form-data)
    String title = request.getPart("title").getSubmittedFileName() == null ?
            request.getParameter("title") : request.getPart("title").getSubmittedFileName();

    String description = request.getPart("description").getSubmittedFileName() == null ?
            request.getParameter("description") : request.getPart("description").getSubmittedFileName();

    String durationStr = request.getParameter("duration");
    int duration = (durationStr != null && !durationStr.isEmpty()) ?
            Integer.parseInt(durationStr) : 0;

    String releaseDateStr = request.getParameter("releaseDate");
    Date releaseDate = (releaseDateStr != null && !releaseDateStr.isEmpty()) ?
            Date.valueOf(releaseDateStr) : null;


    // ------------ XỬ LÝ FILE -------------
    Part filePart = request.getPart("posterFile");
    String fileName = null;

    if (filePart != null && filePart.getSize() > 0) {
        fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

        String uploadPath = getServletContext().getRealPath("") + File.separator + "img";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdir();

        filePart.write(uploadPath + File.separator + fileName);
    }

    // Set vào model
    Movie movie = new Movie();
    movie.setTitle(title);
    movie.setDescription(description);
    movie.setDuration(duration);
    movie.setReleaseDate(releaseDate);
    movie.setPosterUrl(fileName);

    MovieDAO dao = new MovieDAO();
    boolean success = dao.addMovie(movie);

    if (success) {
        response.sendRedirect("MovieListServlet?add_success=1");
    } else {
        response.sendRedirect("MovieListServlet?add_error=1");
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
