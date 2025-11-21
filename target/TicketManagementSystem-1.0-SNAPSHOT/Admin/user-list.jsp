
<%@page import="java.util.List"%>
<%@page import="connect.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    List<User> users = (List<User>) request.getAttribute("users");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>User Management</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">
<%@ include file="side-bar.jsp" %>
<div class ="content">
<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3>User Management</h3>
        <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addUserModal">
            Add User
        </button>
    </div>

    <div class="card shadow-sm">
        <div class="card-body">

            <table class="table table-striped align-middle">
                <thead class="table-dark">
                <tr>
                    <th>Username</th>
                    <th>Full Name</th>
                    <th>Email</th>
                    <th>Role</th>
                    <th>Created At</th>
                    <th>Action</th>
                </tr>
                </thead>

                <tbody>
                <%
                    if (users != null) {
                        for (User u : users) {
                %>
                <tr>
                    <td><%= u.getUsername() %></td>
                    <td><%= u.getFullName() %></td>
                    <td><%= u.getEmail() %></td>
                    <td>
                        <span class="badge bg-<%= u.getRole().equals("ADMIN") ? "danger" : "primary" %>">
                            <%= u.getRole() %>
                        </span>
                    </td>
                    <td><%= u.getCreateAt() %></td>

                    <td>
                        <!-- EDIT BUTTON -->
                        <button class="btn btn-sm btn-warning"
                                data-bs-toggle="modal" data-bs-target="#editModal"
                                onclick="fillEditModal('<%=u.getId()%>', '<%=u.getFullName()%>', '<%=u.getEmail()%>', '<%=u.getRole()%>');">
                            Edit
                        </button>

                        <!-- DELETE -->
                        <a href="<%= request.getContextPath() %>/DeleteUserServlet?id=<%=u.getId()%>"
                           class="btn btn-sm btn-danger"
                           onclick="return confirm('Are you sure to delete this user?');">
                            Delete
                        </a>
                    </td>

                </tr>
                <%  
                        }
                    }
                %>
                </tbody>

            </table>

        </div>
    </div>

</div>
</div>

<!-- BOOTSTRAP MODAL EDIT USER -->
<div class="modal fade" id="editModal" tabindex="-1">
    <div class="modal-dialog">
        <form class="modal-content" action="<%= request.getContextPath() %>/EditUserServlet" method="post">

            <div class="modal-header">
                <h5 class="modal-title">Edit User</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
            </div>

            <div class="modal-body">

                <input type="hidden" id="editUserId" name="id">

                <div class="mb-3">
                    <label class="form-label">Full Name</label>
                    <input type="text" id="editFullName" name="full_name" class="form-control">
                </div>

                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" id="editEmail" name="email" class="form-control">
                </div>

                <div class="mb-3">
                    <label class="form-label">Role</label>
                    <select id="editRole" name="role" class="form-select">
                        <option value="USER">USER</option>
                        <option value="ADMIN">ADMIN</option>
                    </select>
                </div>

            </div>

            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                <button type="submit" class="btn btn-primary">Save Changes</button>
            </div>

        </form>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script>
    function fillEditModal(id, fullName, email, role){
        document.getElementById("editUserId").value = id;
        document.getElementById("editFullName").value = fullName;
        document.getElementById("editEmail").value = email;
        document.getElementById("editRole").value = role;
    }
</script>
<!-- Add User Modal -->
<div class="modal fade" id="addUserModal" tabindex="-1">
  <div class="modal-dialog modal-dialog-centered">
    <div class="modal-content">
      
      <form action="<%= request.getContextPath() %>/AddUserServlet" method="post">
        <div class="modal-header">
          <h5 class="modal-title">Add New User</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
        </div>

        <div class="modal-body">

          <div class="mb-3">
            <label class="form-label">Username</label>
            <input name="username" class="form-control" required>
          </div>

          <div class="mb-3">
            <label class="form-label">Password</label>
            <input name="password" type="password" class="form-control" required>
          </div>

          <div class="mb-3">
            <label class="form-label">Full Name</label>
            <input name="fullName" class="form-control" required>
          </div>

          <div class="mb-3">
            <label class="form-label">Email</label>
            <input name="email" type="email" class="form-control" required>
          </div>

          <div class="mb-3">
            <label class="form-label">Role</label>
            <select name="role" class="form-select">
              <option value="USER">USER</option>
              <option value="ADMIN">ADMIN</option>
            </select>
          </div>

        </div>

        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">
            Cancel
          </button>
          <button type="submit" class="btn btn-primary">
            Add User
          </button>
        </div>

      </form>

    </div>
  </div>
</div>

</body>
</html>
