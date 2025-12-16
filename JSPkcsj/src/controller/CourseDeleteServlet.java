package controller;

import dao.CourseDAO;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/CourseDeleteServlet")
public class CourseDeleteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String page = request.getParameter("page"); // 获取当前页码
        String anchor = "#table-container"; // 锚点名称

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            CourseDAO dao = new CourseDAO();
            boolean success = dao.deleteCourse(id);

            // 可选：可以添加删除成功的消息到session
            if (success) {
                request.getSession().setAttribute("deleteSuccess", "课程删除成功");
            } else {
                request.getSession().setAttribute("deleteError", "课程删除失败");
            }

        } catch (NumberFormatException e) {
            e.printStackTrace();
            request.getSession().setAttribute("deleteError", "课程ID格式错误");
        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("deleteError", "删除课程时发生错误");
        }

        // 构建重定向URL，包含页码和锚点
        String redirectUrl = "CourseListServlet";
        if (page != null && !page.trim().isEmpty()) {
            redirectUrl += "?page=" + page;
        }
        redirectUrl += anchor;

        response.sendRedirect(redirectUrl);
    }
}