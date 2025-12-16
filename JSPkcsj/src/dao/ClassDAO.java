package dao;

import model.Class;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClassDAO {

    public List<Class> getAllClasses() {
        List<Class> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM class";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Class clazz = new Class();
                clazz.setId(rs.getInt("id"));
                clazz.setClassName(rs.getString("class_name"));
                clazz.setDepartment(rs.getString("department"));
                clazz.setCounselor(rs.getString("counselor"));
                list.add(clazz);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 分页获取班级列表
    public List<Class> getClassesByPage(int page, int pageSize) {
        List<Class> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM class ORDER BY id LIMIT ? OFFSET ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, pageSize);
            pstmt.setInt(2, (page - 1) * pageSize);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Class clazz = new Class();
                clazz.setId(rs.getInt("id"));
                clazz.setClassName(rs.getString("class_name"));
                clazz.setDepartment(rs.getString("department"));
                clazz.setCounselor(rs.getString("counselor"));
                list.add(clazz);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 获取总记录数
    public int getTotalCount() {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int count = 0;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM class";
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

    // 分页搜索班级
    public List<Class> searchClasses(String keyword, int page, int pageSize) {
        List<Class> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM class WHERE class_name LIKE ? OR department LIKE ? OR counselor LIKE ? ORDER BY id LIMIT ? OFFSET ?";
            pstmt = conn.prepareStatement(sql);
            String likeKeyword = "%" + keyword + "%";
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);
            pstmt.setString(3, likeKeyword);
            pstmt.setInt(4, pageSize);
            pstmt.setInt(5, (page - 1) * pageSize);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Class clazz = new Class();
                clazz.setId(rs.getInt("id"));
                clazz.setClassName(rs.getString("class_name"));
                clazz.setDepartment(rs.getString("department"));
                clazz.setCounselor(rs.getString("counselor"));
                list.add(clazz);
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
            String sql = "SELECT COUNT(*) FROM class WHERE class_name LIKE ? OR department LIKE ? OR counselor LIKE ?";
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

    public boolean addClass(Class clazz) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO class(class_name, department, counselor) VALUES(?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, clazz.getClassName());
            pstmt.setString(2, clazz.getDepartment());
            pstmt.setString(3, clazz.getCounselor());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    public boolean deleteClass(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM class WHERE id=?";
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

    // 搜索班级（无分页，保持原有功能）
    public List<Class> searchClasses(String keyword) {
        List<Class> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM class WHERE class_name LIKE ? OR department LIKE ? OR counselor LIKE ?";
            pstmt = conn.prepareStatement(sql);
            String likeKeyword = "%" + keyword + "%";
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);
            pstmt.setString(3, likeKeyword);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Class clazz = new Class();
                clazz.setId(rs.getInt("id"));
                clazz.setClassName(rs.getString("class_name"));
                clazz.setDepartment(rs.getString("department"));
                clazz.setCounselor(rs.getString("counselor"));
                list.add(clazz);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }


}