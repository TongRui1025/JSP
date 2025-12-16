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
    <title>编辑课程</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<div class="container">
    <div class="page-title">
        <i class="fas fa-edit"></i>
        <h2>编辑课程信息</h2>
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
        <form action="CourseEditServlet" method="post">
            <input type="hidden" name="id" value="${course.id}">

            <div class="form-group">
                <label for="courseName"><i class="fas fa-book"></i> 课程名称:</label>
                <input type="text" id="courseName" name="courseName" class="form-control"
                       value="${course.courseName}" required placeholder="请输入课程名称">
            </div>

            <div class="form-group">
                <label for="teacher"><i class="fas fa-chalkboard-teacher"></i> 授课教师:</label>
                <input type="text" id="teacher" name="teacher" class="form-control"
                       value="${course.teacher}" required placeholder="请输入授课教师姓名">
            </div>

            <div class="form-group">
                <label for="credit"><i class="fas fa-star"></i> 学分:</label>
                <input type="number" id="credit" name="credit" class="form-control"
                       value="${course.credit}" min="1" max="10" required placeholder="请输入学分(1-10)">
            </div>

            <div class="form-group">
                <label for="courseTime"><i class="fas fa-clock"></i> 上课时间:</label>
                <input type="text" id="courseTime" name="courseTime" class="form-control"
                       value="${course.courseTime}" placeholder="例如：周一 1-2节">
            </div>

            <div class="form-actions">
                <button type="submit" class="btn"><i class="fas fa-sync-alt"></i> 更新课程</button>
                <a href="CourseListServlet" class="btn"><i class="fas fa-arrow-left"></i> 返回列表</a>
            </div>
        </form>

        <c:if test="${not empty error}">
            <div class="error">
                <i class="fas fa-exclamation-circle"></i> ${error}
            </div>
        </c:if>
    </div>
</div>
</body>
</html>