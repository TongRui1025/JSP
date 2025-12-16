package controller;

import dao.ScoreDAO;
import dao.StudentDAO;
import dao.CourseDAO;
import model.Score;
import model.Student;
import model.Course;
import util.DBUtil;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ScoreAddServlet")
public class ScoreAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("=== ScoreAddServlet doGet 开始执行 ===");

        try {
            // 获取学生和课程列表供选择
            StudentDAO studentDAO = new StudentDAO();
            CourseDAO courseDAO = new CourseDAO();

            List<Student> students = studentDAO.getAllStudents();
            List<Course> courses = courseDAO.getAllCourses();

            // 添加详细的调试信息
            System.out.println("=== ScoreAddServlet 详细调试信息 ===");
            System.out.println("学生数量: " + students.size());
            System.out.println("课程数量: " + courses.size());

            // 检查列表内容
            if (students != null) {
                for (Student s : students) {
                    System.out.println("学生: ID=" + s.getId() + ", 学号=" + s.getSno() + ", 姓名=" + s.getName());
                }
            } else {
                System.out.println("学生列表为null");
            }

            if (courses != null) {
                for (Course c : courses) {
                    System.out.println("课程: ID=" + c.getId() + ", 名称=" + c.getCourseName() + ", 教师=" + c.getTeacher());
                }
            } else {
                System.out.println("课程列表为null");
            }

            // 设置请求属性
            request.setAttribute("studentList", students);
            request.setAttribute("courseList", courses);

            // 检查属性是否设置成功
            System.out.println("设置的studentList: " + request.getAttribute("studentList"));
            System.out.println("设置的courseList: " + request.getAttribute("courseList"));

            // 转发到JSP页面
            System.out.println("准备转发到 score_add.jsp");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/score_add.jsp");
            dispatcher.forward(request, response);
            System.out.println("转发完成");

        } catch (Exception e) {
            System.out.println("ScoreAddServlet 发生异常: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "加载数据失败: " + e.getMessage());
            request.getRequestDispatcher("/score_add.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int studentId = Integer.parseInt(request.getParameter("studentId"));
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            double scoreValue = Double.parseDouble(request.getParameter("score"));

            ScoreDAO scoreDAO = new ScoreDAO();

            // 检查是否已存在该学生的这门课程成绩
            if (scoreDAO.isScoreExists(studentId, courseId)) {
                // 如果存在，更新成绩
                Score score = new Score(studentId, courseId, scoreValue);
                boolean success = scoreDAO.updateScore(score);

                if (success) {
                    request.setAttribute("success", "成绩更新成功！");
                } else {
                    request.setAttribute("error", "成绩更新失败！");
                }
            } else {
                // 如果不存在，添加新成绩
                Score score = new Score(studentId, courseId, scoreValue);
                boolean success = scoreDAO.addScore(score);

                if (success) {
                    request.setAttribute("success", "成绩录入成功！");
                } else {
                    request.setAttribute("error", "成绩录入失败！");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "操作失败: " + e.getMessage());
        }

        // 重新加载学生和课程列表
        doGet(request, response);
    }
}