package servlet;

import dao.UserDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/SelectServlet")
public class SelectServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        username = (username == null) ? "" : username.trim();

        try {
            UserDAO dao = new UserDAO();
            User u = dao.selectByUsername(username);

            req.setAttribute("foundUser", u);
            req.getRequestDispatcher("view.jsp").forward(req, resp);

        } catch (Exception e) {
            req.setAttribute("err", "DB Error: " + e.getMessage());
            req.getRequestDispatcher("view.jsp").forward(req, resp);
        }
    }
}
