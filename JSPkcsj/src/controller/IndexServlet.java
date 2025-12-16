package controller;

import dao.StudentDAO;
import dao.CourseDAO;
import dao.ClassDAO;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/index")
public class IndexServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取统计数据
        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        ClassDAO classDAO = new ClassDAO();

        // 设置统计数据到request中
        request.setAttribute("totalStudents", studentDAO.getStudentCount());
        request.setAttribute("totalClasses", classDAO.getAllClasses().size());
        request.setAttribute("totalCourses", courseDAO.getAllCourses().size());

        // 转发到index.jsp
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}