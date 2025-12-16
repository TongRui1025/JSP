package controller;

import dao.ClassDAO;
import dao.StudentDAO;
import model.Student;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/StudentListServlet")
public class StudentListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        StudentDAO dao = new StudentDAO();
        List<Student> list;

        // 获取分页参数
        String pageStr = request.getParameter("page");
        int currentPage = (pageStr != null && !pageStr.isEmpty()) ? Integer.parseInt(pageStr) : 1;
        int pageSize = 10; // 每页显示10条记录

        // 处理搜索和筛选参数
        String searchKeyword = request.getParameter("search");
        String classIdStr = request.getParameter("classId");

        int totalCount;
        int totalPages;

        // 根据不同的查询条件获取数据 - 使用DAO的分页方法
        if (searchKeyword != null && !searchKeyword.trim().isEmpty()) {
            // 搜索情况 - 使用带分页的搜索方法
            totalCount = dao.getSearchCount(searchKeyword);
            totalPages = (int) Math.ceil((double) totalCount / pageSize);
            list = dao.searchStudentsByPage(searchKeyword, currentPage, pageSize);
            request.setAttribute("searchKeyword", searchKeyword);
        } else if (classIdStr != null && !classIdStr.isEmpty()) {
            // 班级筛选情况 - 使用带分页的筛选方法
            int classId = Integer.parseInt(classIdStr);
            totalCount = dao.getClassStudentCount(classId);
            totalPages = (int) Math.ceil((double) totalCount / pageSize);
            list = dao.getStudentsByClassIdPage(classId, currentPage, pageSize);
            request.setAttribute("selectedClassId", classIdStr);
        } else {
            // 普通分页查询
            totalCount = dao.getStudentCount();
            totalPages = (int) Math.ceil((double) totalCount / pageSize);
            list = dao.getStudentsByPage(currentPage, pageSize);
        }

        // 加载所有班级用于筛选下拉框
        ClassDAO classDAO = new ClassDAO();
        request.setAttribute("allClasses", classDAO.getAllClasses());
        request.setAttribute("studentList", list);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("totalCount", totalCount);

        request.getRequestDispatcher("/student_list.jsp").forward(request, response);
    }
}