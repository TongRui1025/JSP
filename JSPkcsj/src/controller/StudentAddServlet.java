package controller;  // 确保包名正确

import dao.ClassDAO;
import dao.StudentDAO;
import model.Class;
import model.Student;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/StudentAddServlet")
public class StudentAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 在显示添加页面之前加载班级列表
        ClassDAO classDAO = new ClassDAO();
        List<Class> classList = classDAO.getAllClasses();

        // 添加调试输出
        System.out.println("=== StudentAddServlet DEBUG ===");
        System.out.println("加载的班级数量: " + (classList != null ? classList.size() : "null"));
        if (classList != null) {
            for (Class clazz : classList) {
                System.out.println("班级: " + clazz.getId() + " - " + clazz.getClassName());
            }
        }

        request.setAttribute("classList", classList);
        request.getRequestDispatcher("/student_add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String sno = request.getParameter("sno");
        String name = request.getParameter("name");
        String gender = request.getParameter("gender");
        int classId = Integer.parseInt(request.getParameter("classId"));
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");

        Student student = new Student(sno, name, gender, classId, phone, email);
        StudentDAO dao = new StudentDAO();
        boolean success = dao.addStudent(student);

        if (success) {
            response.sendRedirect("StudentListServlet");
        } else {
            request.setAttribute("error", "添加学生失败，学号可能已存在！");
            // 重新加载班级列表
            ClassDAO classDAO = new ClassDAO();
            List<Class> classList = classDAO.getAllClasses();
            request.setAttribute("classList", classList);
            request.getRequestDispatcher("/student_add.jsp").forward(request, response);
        }
    }
}