package controller;

import dao.ClassDAO;
import model.Class;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ClassAddServlet")
public class ClassAddServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String className = request.getParameter("className");
        String department = request.getParameter("department");
        String counselor = request.getParameter("counselor");

        Class clazz = new Class(className, department, counselor);
        ClassDAO dao = new ClassDAO();
        boolean success = dao.addClass(clazz);

        if (success) {
            response.sendRedirect("ClassListServlet");
        } else {
            request.setAttribute("error", "添加班级失败！");
            // 重新加载班级列表
            List<Class> classList = dao.getAllClasses();
            request.setAttribute("classList", classList);
            request.getRequestDispatcher("/class_list.jsp").forward(request, response);
        }
    }
}