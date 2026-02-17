<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Registration Page</title>
  <style>
    body { font-family: Arial, sans-serif; }
    .wrap { width: 820px; margin: 20px auto; }
    h2 { text-align: center; color: #d14; text-decoration: underline; }
    table { width: 100%; border-collapse: collapse; border: 1px solid #aaa; }
    td { padding: 12px; border: 1px solid #aaa; }
    .label { width: 180px; font-weight: bold; }
    input[type=text], input[type=password] { width: 330px; padding: 7px; }
    .btn { padding: 7px 28px; font-size: 18px; font-weight: bold; }
  </style>
</head>
<body>
<div class="wrap">
  <h2>Registration Page</h2>

  <p style="color:red;"><b>${requestScope.msg}</b></p>

  <form method="post" action="RegisterServlet">
    <table>
      <tr>
        <td class="label">UserName</td>
        <td><input type="text" name="username" /></td>
      </tr>
      <tr>
        <td class="label">Password</td>
        <td><input type="password" name="password" /></td>
      </tr>
      <tr>
        <td class="label">Mobile Number</td>
        <td><input type="text" name="mobile" /></td>
      </tr>
      <tr>
        <td class="label">Email Id</td>
        <td><input type="text" name="email" /></td>
      </tr>
      <tr>
        <td class="label"></td>
        <td><button class="btn" type="submit">Submit</button></td>
      </tr>
    </table>
  </form>

  <p style="margin-top:18px;">
  </p>
</div>
</body>
</html>
