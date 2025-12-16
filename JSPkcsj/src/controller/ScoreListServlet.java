package controller;

import dao.ScoreDAO;
import model.Score;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ScoreListServlet")
public class ScoreListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ScoreDAO dao = new ScoreDAO();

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

        // 处理成功和错误消息（URL解码）
        String success = request.getParameter("success");
        String error = request.getParameter("error");

        if (success != null) {
            success = java.net.URLDecoder.decode(success, "UTF-8");
            request.setAttribute("success", success);
        }
        if (error != null) {
            error = java.net.URLDecoder.decode(error, "UTF-8");
            request.setAttribute("error", error);
        }

        // 获取分页数据
        List<Score> list = dao.getScoresByPage(page, pageSize);
        int totalCount = dao.getTotalCount();
        int totalPages = (int) Math.ceil((double) totalCount / pageSize);

        // 设置请求属性
        request.setAttribute("scoreList", list);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("totalCount", totalCount);
        request.setAttribute("pageSize", pageSize);

        request.getRequestDispatcher("/score_list.jsp").forward(request, response);
    }
}