package dao;

import model.Student;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // 获取所有学生信息（包含班级名称）
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT s.*, c.class_name FROM student s LEFT JOIN class c ON s.class_id = c.id";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setSno(rs.getString("sno"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setClassName(rs.getString("class_name"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                list.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 根据ID获取学生
    public Student getStudentById(int id) {
        Student student = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT s.*, c.class_name FROM student s LEFT JOIN class c ON s.class_id = c.id WHERE s.id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                student = new Student();
                student.setId(rs.getInt("id"));
                student.setSno(rs.getString("sno"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setClassName(rs.getString("class_name"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return student;
    }

    // 添加学生
    public boolean addStudent(Student student) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO student(sno, name, gender, class_id, phone, email) VALUES(?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, student.getSno());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getGender());
            pstmt.setInt(4, student.getClassId());
            pstmt.setString(5, student.getPhone());
            pstmt.setString(6, student.getEmail());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    // 更新学生信息
    public boolean updateStudent(Student student) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE student SET sno=?, name=?, gender=?, class_id=?, phone=?, email=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, student.getSno());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getGender());
            pstmt.setInt(4, student.getClassId());
            pstmt.setString(5, student.getPhone());
            pstmt.setString(6, student.getEmail());
            pstmt.setInt(7, student.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    // 搜索学生
    public List<Student> searchStudents(String keyword) {
        List<Student> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT s.*, c.class_name FROM student s LEFT JOIN class c ON s.class_id = c.id " +
                    "WHERE s.name LIKE ? OR s.sno LIKE ? OR c.class_name LIKE ?";
            pstmt = conn.prepareStatement(sql);
            String likeKeyword = "%" + keyword + "%";
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);
            pstmt.setString(3, likeKeyword);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setSno(rs.getString("sno"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setClassName(rs.getString("class_name"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                list.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 删除学生
    public boolean deleteStudent(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM student WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    // 分页获取学生
    public List<Student> getStudentsByPage(int page, int pageSize) {
        List<Student> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT s.*, c.class_name FROM student s LEFT JOIN class c ON s.class_id = c.id " +
                    "LIMIT ? OFFSET ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, pageSize);
            pstmt.setInt(2, (page - 1) * pageSize);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setSno(rs.getString("sno"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setClassName(rs.getString("class_name"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                list.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 获取学生总数
    public int getStudentCount() {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int count = 0;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM student";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return count;
    }
    public List<Student> getStudentsByClassId(int classId) {
        List<Student> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT s.*, c.class_name FROM student s LEFT JOIN class c ON s.class_id = c.id WHERE s.class_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, classId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setSno(rs.getString("sno"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setClassName(rs.getString("class_name"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                list.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    public List<Student> getStudentsByFilter(String searchKeyword, String classIdStr) {
        List<Student> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();

            // 构建动态SQL
            StringBuilder sql = new StringBuilder(
                    "SELECT s.*, c.class_name FROM student s LEFT JOIN class c ON s.class_id = c.id WHERE 1=1"
            );
            List<Object> params = new ArrayList<>();

            // 添加搜索条件
            if (searchKeyword != null && !searchKeyword.trim().isEmpty()) {
                sql.append(" AND (s.name LIKE ? OR s.sno LIKE ? OR c.class_name LIKE ?)");
                String likeKeyword = "%" + searchKeyword + "%";
                params.add(likeKeyword);
                params.add(likeKeyword);
                params.add(likeKeyword);
            }

            // 添加班级筛选条件
            if (classIdStr != null && !classIdStr.isEmpty()) {
                sql.append(" AND s.class_id = ?");
                params.add(Integer.parseInt(classIdStr));
            }

            pstmt = conn.prepareStatement(sql.toString());

            // 设置参数
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setSno(rs.getString("sno"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setClassName(rs.getString("class_name"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                list.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 带搜索和分页的查询
    public List<Student> searchStudentsByPage(String keyword, int page, int pageSize) {
        List<Student> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT s.*, c.class_name FROM student s LEFT JOIN class c ON s.class_id = c.id " +
                    "WHERE s.name LIKE ? OR s.sno LIKE ? OR c.class_name LIKE ? " +
                    "LIMIT ? OFFSET ?";
            pstmt = conn.prepareStatement(sql);
            String likeKeyword = "%" + keyword + "%";
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);
            pstmt.setString(3, likeKeyword);
            pstmt.setInt(4, pageSize);
            pstmt.setInt(5, (page - 1) * pageSize);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setSno(rs.getString("sno"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setClassName(rs.getString("class_name"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                list.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 获取搜索结果的记录数
    public int getSearchCount(String keyword) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int count = 0;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM student s LEFT JOIN class c ON s.class_id = c.id " +
                    "WHERE s.name LIKE ? OR s.sno LIKE ? OR c.class_name LIKE ?";
            pstmt = conn.prepareStatement(sql);
            String likeKeyword = "%" + keyword + "%";
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);
            pstmt.setString(3, likeKeyword);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return count;
    }

    // 获取班级学生总数
    public int getClassStudentCount(int classId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int count = 0;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM student WHERE class_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, classId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return count;
    }

    // 分页获取班级学生
    public List<Student> getStudentsByClassIdPage(int classId, int page, int pageSize) {
        List<Student> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT s.*, c.class_name FROM student s LEFT JOIN class c ON s.class_id = c.id " +
                    "WHERE s.class_id = ? LIMIT ? OFFSET ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, classId);
            pstmt.setInt(2, pageSize);
            pstmt.setInt(3, (page - 1) * pageSize);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setSno(rs.getString("sno"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setClassName(rs.getString("class_name"));
                student.setPhone(rs.getString("phone"));
                student.setEmail(rs.getString("email"));
                list.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }
}