package controller;

import dao.CourseDAO;
import model.Course;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/CourseListServlet")
public class CourseListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        CourseDAO dao = new CourseDAO();

        // 分页参数
        int page = 1;
        int pageSize = 10; // 每页显示10条记录

        try {
            String pageParam = request.getParameter("page");
            if (pageParam != null && !pageParam.trim().isEmpty()) {
                page = Integer.parseInt(pageParam);
            }
        } catch (NumberFormatException e) {
            page = 1;
        }

        // 获取数据
        List<Course> list = dao.getCoursesByPage(page, pageSize);
        int totalCount = dao.getTotalCount();
        int totalPages = (int) Math.ceil((double) totalCount / pageSize);

        // 设置请求属性
        request.setAttribute("courseList", list);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("totalCount", totalCount);
        request.setAttribute("pageSize", pageSize);

        request.getRequestDispatcher("/course_list.jsp").forward(request, response);
    }
}