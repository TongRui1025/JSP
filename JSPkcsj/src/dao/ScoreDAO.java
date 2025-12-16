package dao;

import model.Score;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScoreDAO {

    public List<Score> getAllScores() {
        List<Score> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT sc.*, s.name as student_name, c.course_name " +
                    "FROM score sc " +
                    "LEFT JOIN student s ON sc.student_id = s.id " +
                    "LEFT JOIN course c ON sc.course_id = c.id";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Score score = new Score();
                score.setId(rs.getInt("id"));
                score.setStudentId(rs.getInt("student_id"));
                score.setCourseId(rs.getInt("course_id"));
                score.setScore(rs.getDouble("score"));
                score.setStudentName(rs.getString("student_name"));
                score.setCourseName(rs.getString("course_name"));
                list.add(score);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 添加缺失的统计方法
    public List<Object[]> getScoreStatistics() {
        List<Object[]> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT c.course_name, " +
                    "COUNT(sc.id) as student_count, " +
                    "ROUND(AVG(COALESCE(sc.score, 0)), 2) as avg_score, " +
                    "ROUND(MAX(COALESCE(sc.score, 0)), 2) as max_score, " +
                    "ROUND(MIN(COALESCE(sc.score, 0)), 2) as min_score " +
                    "FROM score sc " +
                    "LEFT JOIN course c ON sc.course_id = c.id " +
                    "GROUP BY c.course_name";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Object[] stats = new Object[5];
                stats[0] = rs.getString("course_name");      // 课程名称
                stats[1] = rs.getInt("student_count");       // 选课人数
                stats[2] = rs.getDouble("avg_score");        // 平均分
                stats[3] = rs.getDouble("max_score");        // 最高分
                stats[4] = rs.getDouble("min_score");        // 最低分
                list.add(stats);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 根据学生ID获取成绩
    public List<Score> getScoresByStudentId(int studentId) {
        List<Score> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT sc.*, c.course_name " +
                    "FROM score sc " +
                    "LEFT JOIN course c ON sc.course_id = c.id " +
                    "WHERE sc.student_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Score score = new Score();
                score.setId(rs.getInt("id"));
                score.setStudentId(rs.getInt("student_id"));
                score.setCourseId(rs.getInt("course_id"));
                score.setScore(rs.getDouble("score"));
                score.setCourseName(rs.getString("course_name"));
                list.add(score);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 检查成绩是否已存在
    public boolean isScoreExists(int studentId, int courseId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT id FROM score WHERE student_id = ? AND course_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            pstmt.setInt(2, courseId);
            rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
    }

    // 更新成绩
    public boolean updateScore(Score score) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE score SET score = ? WHERE student_id = ? AND course_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setDouble(1, score.getScore());
            pstmt.setInt(2, score.getStudentId());
            pstmt.setInt(3, score.getCourseId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    public boolean addScore(Score score) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO score(student_id, course_id, score) VALUES(?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, score.getStudentId());
            pstmt.setInt(2, score.getCourseId());
            pstmt.setDouble(3, score.getScore());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    public Score getScoreById(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT sc.*, s.name as student_name, c.course_name " +
                    "FROM score sc " +
                    "LEFT JOIN student s ON sc.student_id = s.id " +
                    "LEFT JOIN course c ON sc.course_id = c.id " +
                    "WHERE sc.id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                Score score = new Score();
                score.setId(rs.getInt("id"));
                score.setStudentId(rs.getInt("student_id"));
                score.setCourseId(rs.getInt("course_id"));
                score.setScore(rs.getDouble("score"));
                score.setStudentName(rs.getString("student_name"));
                score.setCourseName(rs.getString("course_name"));
                return score;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return null;
    }

    // 根据ID删除成绩
    public boolean deleteScoreById(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM score WHERE id = ?";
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

    // 根据ID更新成绩
    public boolean updateScoreById(Score score) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE score SET student_id = ?, course_id = ?, score = ? WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, score.getStudentId());
            pstmt.setInt(2, score.getCourseId());
            pstmt.setDouble(3, score.getScore());
            pstmt.setInt(4, score.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    // 获取分页成绩列表
    public List<Score> getScoresByPage(int page, int pageSize) {
        List<Score> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT sc.*, s.name as student_name, c.course_name " +
                    "FROM score sc " +
                    "LEFT JOIN student s ON sc.student_id = s.id " +
                    "LEFT JOIN course c ON sc.course_id = c.id " +
                    "ORDER BY sc.id ASC LIMIT ? OFFSET ?";  // 修改这里：DESC改为ASC
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, pageSize);
            pstmt.setInt(2, (page - 1) * pageSize);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Score score = new Score();
                score.setId(rs.getInt("id"));
                score.setStudentId(rs.getInt("student_id"));
                score.setCourseId(rs.getInt("course_id"));
                score.setScore(rs.getDouble("score"));
                score.setStudentName(rs.getString("student_name"));
                score.setCourseName(rs.getString("course_name"));
                list.add(score);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 获取成绩总数
    public int getTotalCount() {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int count = 0;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM score";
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
}