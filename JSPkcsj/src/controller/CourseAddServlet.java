package controller;

import dao.CourseDAO;
import model.Course;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/CourseAddServlet")
public class CourseAddServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String courseName = request.getParameter("courseName");
        String teacher = request.getParameter("teacher");
        int credit = Integer.parseInt(request.getParameter("credit"));
        String courseTime = request.getParameter("courseTime");

        Course course = new Course(courseName, teacher, credit, courseTime);
        CourseDAO dao = new CourseDAO();
        boolean success = dao.addCourse(course);

        if (success) {
            response.sendRedirect("CourseListServlet");
        } else {
            request.setAttribute("error", "添加课程失败！");
            request.getRequestDispatcher("/course_add.jsp").forward(request, response);
        }
    }
}