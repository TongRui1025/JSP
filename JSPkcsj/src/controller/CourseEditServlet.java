package controller;

import dao.CourseDAO;
import model.Course;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/CourseEditServlet")
public class CourseEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            CourseDAO dao = new CourseDAO();
            Course course = dao.getCourseById(id);

            if (course != null) {
                request.setAttribute("course", course);
                request.getRequestDispatcher("/course_edit.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "未找到指定的课程信息");
                request.getRequestDispatcher("/CourseListServlet").forward(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "课程ID格式错误");
            request.getRequestDispatcher("/CourseListServlet").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            // 获取表单数据
            int id = Integer.parseInt(request.getParameter("id"));
            String courseName = request.getParameter("courseName");
            String teacher = request.getParameter("teacher");
            int credit = Integer.parseInt(request.getParameter("credit"));
            String courseTime = request.getParameter("courseTime");

            // 验证数据
            if (courseName == null || courseName.trim().isEmpty()) {
                request.setAttribute("error", "课程名称不能为空");
                forwardToEditPage(id, request, response);
                return;
            }

            if (teacher == null || teacher.trim().isEmpty()) {
                request.setAttribute("error", "授课教师不能为空");
                forwardToEditPage(id, request, response);
                return;
            }

            if (credit < 1 || credit > 10) {
                request.setAttribute("error", "学分必须在1-10之间");
                forwardToEditPage(id, request, response);
                return;
            }

            // 创建课程对象
            Course course = new Course();
            course.setId(id);
            course.setCourseName(courseName.trim());
            course.setTeacher(teacher.trim());
            course.setCredit(credit);
            course.setCourseTime(courseTime != null ? courseTime.trim() : "");

            // 更新数据库
            CourseDAO dao = new CourseDAO();
            boolean success = dao.updateCourse(course);

            if (success) {
                response.sendRedirect("CourseListServlet");
            } else {
                request.setAttribute("error", "课程信息更新失败！");
                forwardToEditPage(id, request, response);
            }

        } catch (NumberFormatException e) {
            request.setAttribute("error", "学分格式错误，请输入1-10之间的整数");
            String idParam = request.getParameter("id");
            if (idParam != null && !idParam.isEmpty()) {
                forwardToEditPage(Integer.parseInt(idParam), request, response);
            } else {
                response.sendRedirect("CourseListServlet");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "系统错误：" + e.getMessage());
            response.sendRedirect("CourseListServlet");
        }
    }

    private void forwardToEditPage(int id, HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        CourseDAO dao = new CourseDAO();
        Course course = dao.getCourseById(id);
        if (course != null) {
            request.setAttribute("course", course);
        }
        request.getRequestDispatcher("/course_edit.jsp").forward(request, response);
    }
}