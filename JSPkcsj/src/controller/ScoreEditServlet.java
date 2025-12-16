package controller;

import dao.ScoreDAO;
import dao.StudentDAO;
import dao.CourseDAO;
import model.Score;
import model.Student;
import model.Course;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ScoreEditServlet")
public class ScoreEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");

        System.out.println("=== ScoreEditServlet doGet 被调用，ID: " + idStr + " ===");

        if (idStr != null && !idStr.isEmpty()) {
            try {
                int scoreId = Integer.parseInt(idStr);
                ScoreDAO scoreDAO = new ScoreDAO();

                // 使用DAO的getScoreById方法
                Score score = scoreDAO.getScoreById(scoreId);

                if (score != null) {
                    System.out.println("找到成绩记录: " + score.getId());

                    // 加载学生和课程列表
                    StudentDAO studentDAO = new StudentDAO();
                    CourseDAO courseDAO = new CourseDAO();
                    List<Student> students = studentDAO.getAllStudents();
                    List<Course> courses = courseDAO.getAllCourses();

                    request.setAttribute("score", score);
                    request.setAttribute("studentList", students);
                    request.setAttribute("courseList", courses);
                    request.getRequestDispatcher("/score_edit.jsp").forward(request, response);
                    return;
                } else {
                    System.out.println("未找到成绩记录");
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        response.sendRedirect("ScoreListServlet?error=未找到成绩记录");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        System.out.println("=== ScoreEditServlet doPost 被调用 ===");

        try {
            int scoreId = Integer.parseInt(request.getParameter("id"));
            int studentId = Integer.parseInt(request.getParameter("studentId"));
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            double scoreValue = Double.parseDouble(request.getParameter("score"));

            ScoreDAO scoreDAO = new ScoreDAO();

            // 创建成绩对象
            Score score = new Score(studentId, courseId, scoreValue);
            score.setId(scoreId);

            // 使用updateScoreById方法
            boolean success = scoreDAO.updateScoreById(score);

            System.out.println("更新结果: " + success);

            if (success) {
                String encodedMsg = java.net.URLEncoder.encode("成绩更新成功", "UTF-8");
                response.sendRedirect("ScoreListServlet?success=" + encodedMsg);
            } else {
                String encodedMsg = java.net.URLEncoder.encode("成绩更新失败", "UTF-8");
                response.sendRedirect("ScoreListServlet?error=" + encodedMsg);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ScoreListServlet?error=更新过程中发生错误");
        }
    }
}