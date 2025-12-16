package controller;

import dao.ScoreDAO;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/ScoreDeleteServlet")
public class ScoreDeleteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");

        System.out.println("=== ScoreDeleteServlet 被调用，ID: " + idStr + " ===");

        if (idStr != null && !idStr.isEmpty()) {
            try {
                int scoreId = Integer.parseInt(idStr);
                ScoreDAO scoreDAO = new ScoreDAO();

                // 直接使用DAO的deleteScoreById方法
                boolean success = scoreDAO.deleteScoreById(scoreId);

                System.out.println("删除结果: " + success);

                if (success) {
                    String encodedMsg = java.net.URLEncoder.encode("成绩删除成功", "UTF-8");
                    response.sendRedirect("ScoreListServlet?success=" + encodedMsg);
                } else {
                    String encodedMsg = java.net.URLEncoder.encode("成绩删除失败", "UTF-8");
                    response.sendRedirect("ScoreListServlet?error=" + encodedMsg);
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
                response.sendRedirect("ScoreListServlet?error=无效的成绩ID格式");
            }
        } else {
            response.sendRedirect("ScoreListServlet?error=未提供成绩ID");
        }
    }

}