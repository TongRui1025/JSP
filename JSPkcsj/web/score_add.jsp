<%--
  Created by IntelliJ IDEA.
  User: TR
  Date: 2025/11/18/0018
  Time: 8:32
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>录入成绩</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<div class="container">
    <div class="page-title">
        <i class="fas fa-edit"></i>
        <h2>录入学生成绩</h2>
    </div>

    <div class="nav-menu">
        <a href="index"><i class="fas fa-home"></i>首页</a>
        <a href="StudentListServlet"><i class="fas fa-user-graduate"></i>学生管理</a>
        <a href="ClassListServlet"><i class="fas fa-users"></i>班级管理</a>
        <a href="CourseListServlet"><i class="fas fa-book"></i>课程管理</a>
        <a href="ScoreListServlet"><i class="fas fa-chart-bar"></i>成绩管理</a>
        <a href="StatisticsServlet"><i class="fas fa-chart-pie"></i>数据统计</a>
    </div>

    <div class="form-container">
        <form action="ScoreAddServlet" method="post">
            <div class="form-group">
                <label for="studentId"><i class="fas fa-user-graduate"></i> 选择学生:</label>
                <select id="studentId" name="studentId" class="form-control form-select" required>
                    <option value="">--请选择学生--</option>
                    <c:forEach items="${studentList}" var="student">
                        <option value="${student.id}">${student.sno} - ${student.name}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="courseId"><i class="fas fa-book"></i> 选择课程:</label>
                <select id="courseId" name="courseId" class="form-control form-select" required>
                    <option value="">--请选择课程--</option>
                    <c:forEach items="${courseList}" var="course">
                        <option value="${course.id}">${course.courseName} - ${course.teacher}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="score"><i class="fas fa-chart-bar"></i> 成绩:</label>
                <input type="number" id="score" name="score" class="form-control" min="0" max="100" step="0.1" required placeholder="请输入成绩(0-100)">
            </div>

            <div class="form-actions">
                <button type="submit" class="btn"><i class="fas fa-save"></i> 录入成绩</button>
                <a href="ScoreListServlet" class="btn"><i class="fas fa-arrow-left"></i> 返回</a>
            </div>
        </form>

        <c:if test="${not empty error}">
            <div class="error">
                <i class="fas fa-exclamation-circle"></i> ${error}
            </div>
        </c:if>

        <c:if test="${not empty success}">
            <div class="success">
                <i class="fas fa-check-circle"></i> ${success}
            </div>
        </c:if>
    </div>
</div>
</body>
</html>