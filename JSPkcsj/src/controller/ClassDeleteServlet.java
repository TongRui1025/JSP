package controller;

import dao.ClassDAO;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/ClassDeleteServlet")
public class ClassDeleteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        ClassDAO dao = new ClassDAO();
        boolean success = dao.deleteClass(id);

        response.sendRedirect("ClassListServlet");
    }
}