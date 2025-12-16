package controller;

import dao.StudentDAO;
import dao.ScoreDAO;
import dao.CourseDAO;
import dao.ClassDAO;
import model.Student;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

@WebServlet("/StatisticsServlet")
public class StatisticsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取分页参数
        int classPage = getParameterInt(request, "classPage", 1);
        int coursePage = getParameterInt(request, "coursePage", 1);
        int pageSize = 5; // 每页显示5条

        StudentDAO studentDAO = new StudentDAO();
        ScoreDAO scoreDAO = new ScoreDAO();
        CourseDAO courseDAO = new CourseDAO();
        ClassDAO classDAO = new ClassDAO();

        List<Student> students = studentDAO.getAllStudents();
        List<Object[]> allScoreStats = scoreDAO.getScoreStatistics();

        // 统计各班级学生人数
        Map<String, Integer> allClassCount = new HashMap<>();
        for (Student student : students) {
            String className = student.getClassName();
            if (className != null) {
                allClassCount.put(className, allClassCount.getOrDefault(className, 0) + 1);
            }
        }

        // 分页处理
        Map<String, Integer> pagedClassCount = getPagedMap(allClassCount, classPage, pageSize);
        List<Object[]> pagedScoreStats = getPagedData(allScoreStats, coursePage, pageSize);

        // 计算总页数
        int classTotalPages = (int) Math.ceil((double) allClassCount.size() / pageSize);
        int courseTotalPages = (int) Math.ceil((double) allScoreStats.size() / pageSize);

        // 添加更多统计信息
        request.setAttribute("totalStudents", students.size());
        request.setAttribute("totalCourses", courseDAO.getAllCourses().size());
        request.setAttribute("totalClasses", classDAO.getAllClasses().size());
        request.setAttribute("classCount", pagedClassCount);
        request.setAttribute("scoreStats", pagedScoreStats);

        // 添加分页信息
        request.setAttribute("classPage", classPage);
        request.setAttribute("coursePage", coursePage);
        request.setAttribute("classTotalPages", classTotalPages);
        request.setAttribute("courseTotalPages", courseTotalPages);
        request.setAttribute("pageSize", pageSize);

        request.getRequestDispatcher("/statistics.jsp").forward(request, response);
    }

    // 辅助方法：获取整数参数
    private int getParameterInt(HttpServletRequest request, String param, int defaultValue) {
        try {
            return Integer.parseInt(request.getParameter(param));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    // 辅助方法：列表分页
    private List<Object[]> getPagedData(List<Object[]> data, int page, int pageSize) {
        int fromIndex = (page - 1) * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, data.size());
        if (fromIndex >= data.size()) {
            return new ArrayList<>();
        }
        return data.subList(fromIndex, toIndex);
    }

    // 辅助方法：Map分页
    private Map<String, Integer> getPagedMap(Map<String, Integer> map, int page, int pageSize) {
        List<String> keys = new ArrayList<>(map.keySet());
        Map<String, Integer> pagedMap = new HashMap<>();

        int fromIndex = (page - 1) * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, keys.size());

        if (fromIndex < keys.size()) {
            for (int i = fromIndex; i < toIndex; i++) {
                String key = keys.get(i);
                pagedMap.put(key, map.get(key));
            }
        }
        return pagedMap;
    }
}