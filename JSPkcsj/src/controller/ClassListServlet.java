package controller;

import dao.ClassDAO;
import model.Class;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ClassListServlet")
public class ClassListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ClassDAO dao = new ClassDAO();
        List<Class> list;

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

        // 处理搜索
        String searchKeyword = request.getParameter("search");
        int totalCount;
        int totalPages;

        if (searchKeyword != null && !searchKeyword.trim().isEmpty()) {
            // 搜索条件下的分页 - 使用带分页的搜索方法
            totalCount = dao.getSearchCount(searchKeyword);
            list = dao.searchClasses(searchKeyword, page, pageSize);
            request.setAttribute("searchKeyword", searchKeyword);
        } else {
            // 全部数据的分页 - 使用分页查询方法
            totalCount = dao.getTotalCount();
            list = dao.getClassesByPage(page, pageSize);
        }

        // 计算总页数
        totalPages = (int) Math.ceil((double) totalCount / pageSize);

        // 设置请求属性
        request.setAttribute("classList", list);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("totalCount", totalCount);
        request.setAttribute("pageSize", pageSize);

        request.getRequestDispatcher("/class_list.jsp").forward(request, response);
    }
}