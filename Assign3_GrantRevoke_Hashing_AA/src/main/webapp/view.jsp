<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="model.User" %>
<!DOCTYPE html>
<html>
<head><title>View</title></head>
<body style="font-family: Arial, sans-serif;">
  <h2>Selected Data</h2>

  <p style="color:red;"><b>${requestScope.err}</b></p>

  <%
    User u = (User) request.getAttribute("foundUser");
    if (u == null) {
  %>
      <p>No user found.</p>
  <%
    } else {
  %>
      <p><b>Username:</b> <%= u.getUsername() %></p>
      <p><b>Mobile:</b> <%= u.getMobile() %></p>
      <p><b>Email:</b> <%= u.getEmail() %></p>
      <p><b>Password Hash (MD5):</b> <%= u.getPasswordHash() %></p>
  <%
    }
  %>

  <p><a href="registration.jsp">Back</a></p>
</body>
</html>
