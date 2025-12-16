package controller;

import dao.StudentDAO;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/StudentDeleteServlet")
public class StudentDeleteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        StudentDAO dao = new StudentDAO();
        boolean success = dao.deleteStudent(id);

        if (success) {
            response.sendRedirect("StudentListServlet");
        } else {
            request.setAttribute("error", "删除学生失败！");
            request.getRequestDispatcher("/StudentListServlet").forward(request, response);
        }
    }
}