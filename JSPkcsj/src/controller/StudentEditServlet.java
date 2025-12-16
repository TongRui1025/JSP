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

@WebServlet("/StudentEditServlet")
public class StudentEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));

        StudentDAO studentDAO = new StudentDAO();
        Student student = studentDAO.getStudentById(id);

        ClassDAO classDAO = new ClassDAO();
        List<Class> classList = classDAO.getAllClasses();

        request.setAttribute("student", student);
        request.setAttribute("classList", classList);
        request.getRequestDispatcher("/student_edit.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        int id = Integer.parseInt(request.getParameter("id"));
        String sno = request.getParameter("sno");
        String name = request.getParameter("name");
        String gender = request.getParameter("gender");
        int classId = Integer.parseInt(request.getParameter("classId"));
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");

        Student student = new Student();
        student.setId(id);
        student.setSno(sno);
        student.setName(name);
        student.setGender(gender);
        student.setClassId(classId);
        student.setPhone(phone);
        student.setEmail(email);

        StudentDAO dao = new StudentDAO();
        boolean success = dao.updateStudent(student);

        if (success) {
            response.sendRedirect("StudentListServlet");
        } else {
            request.setAttribute("error", "更新学生信息失败！");
            // 重新加载数据
            request.setAttribute("student", student);
            ClassDAO classDAO = new ClassDAO();
            List<Class> classList = classDAO.getAllClasses();
            request.setAttribute("classList", classList);
            request.getRequestDispatcher("/student_edit.jsp").forward(request, response);
        }
    }
}