<%-- 
    Document   : Invoice
    Created on : Nov 7, 2025, 5:45:53 PM
    Author     : Admin
--%>

<%@page import="java.util.HashMap"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="connect.DBconnect"%>
<%@page import="java.sql.Connection"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
  String paymentIds = request.getParameter("paymentIds");
  if (paymentIds==null) { out.println("No payments"); return;}
  String[] pids = paymentIds.split(",");
  double total = 0;
  List<Map<String,Object>> rows = new ArrayList<>();
  try (Connection conn = DBconnect.getConnection()) {
    for (String pid : pids) {
      pid = pid.trim();
      if (pid.isEmpty()) continue;
      String sql = "SELECT p.id as pid, p.amount, p.method, p.paid_at, t.id as ticket_id, s.seat_number, m.title, st.start_time " +
                   "FROM payments p JOIN tickets t ON p.ticket_id=t.id JOIN seats s ON t.seat_id=s.id " +
                   "JOIN showtime st ON t.showtime_id=st.id JOIN movies m ON st.movie_id=m.id WHERE p.id=?";
      PreparedStatement ps = conn.prepareStatement(sql);
      ps.setInt(1, Integer.parseInt(pid));
      ResultSet rs = ps.executeQuery();
      if (rs.next()) {
        Map<String,Object> row = new HashMap<>();
        row.put("pid", rs.getInt("pid"));
        row.put("amount", rs.getDouble("amount"));
        row.put("method", rs.getString("method"));
        row.put("paid_at", rs.getTimestamp("paid_at"));
        row.put("ticket_id", rs.getInt("ticket_id"));
        row.put("seat", rs.getString("seat_number"));
        row.put("movie", rs.getString("title"));
        row.put("time", rs.getTimestamp("start_time"));
        total += rs.getDouble("amount");
        rows.add(row);
      }
    }
  } catch(Exception e){ e.printStackTrace(); }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Invoice</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
  <body class="bg-light">

  <jsp:include page="Header.jsp"/>

  <div class="container mt-5 pt-5">
    <div class="card shadow p-4">
      <h2 class="mb-4 text-center text-primary">Invoice</h2>

      <div class="table-responsive">
        <table class="table table-bordered table-striped align-middle text-center">
          <thead class="table-dark">
            <tr>
              <th>Movie</th>
              <th>Seat</th>
              <th>Amount (VND)</th>
              <th>Method</th>
              <th>Paid At</th>
            </tr>
          </thead>
          <tbody>
            <% for (Map<String,Object> r : rows) { %>
              <tr>
                <td><%= r.get("movie") %></td>
                <td><%= r.get("seat") %></td>
                <td><%= String.format("%,.0f", (Double)r.get("amount")) %></td>
                <td><span class="badge bg-success"><%= r.get("method") %></span></td>
                <td><%= r.get("paid_at") %></td>
              </tr>
            <% } %>
          </tbody>
        </table>
      </div>

      <div class="text-end mt-3">
        <h4 class="fw-bold">Total: 
          <span class="text-danger"><%= String.format("%,.0f", total) %> VND</span>
        </h4>
      </div>

      <div class="text-center mt-4">
        <a href="Home.jsp" class="btn btn-primary px-4">Back to Home</a>
      </div>
    </div>
  </div>

</body>
</html>
