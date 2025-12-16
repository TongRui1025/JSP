<%--
  Created by IntelliJ IDEA.
  User: TR
  Date: 2025/11/11/0011
  Time: 10:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>高校学生管理系统</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>
<div class="container">
    <div class="page-title" style="justify-content: center; text-align: center;">
        <i class="fas fa-graduation-cap" style="font-size: 2em; vertical-align: middle; margin-top: -20px;"></i>
        <h1>欢迎使用高校学生管理系统</h1>
    </div>

    <c:if test="${not empty sessionScope.user}">
        <div class="nav-menu">
            <a href="StudentListServlet"><i class="fas fa-user-graduate"></i>学生管理</a>
            <a href="ClassListServlet"><i class="fas fa-users"></i>班级管理</a>
            <a href="CourseListServlet"><i class="fas fa-book"></i>课程管理</a>
            <a href="ScoreListServlet"><i class="fas fa-chart-bar"></i>成绩管理</a>
            <a href="StatisticsServlet"><i class="fas fa-chart-pie"></i>数据统计</a>
            <a href="LogoutServlet" style="float:right"><i class="fas fa-sign-out-alt"></i>退出</a>
            <span style="float:right; color:white; padding:14px 16px;">
                <i class="fas fa-user"></i> 欢迎，${sessionScope.user.username}
            </span>
        </div>

        <div class="dashboard">
            <h2><i class="fas fa-tachometer-alt"></i> 系统概览</h2>
            <div class="stats-container">
                <div class="stat-card">
                    <i class="fas fa-user-graduate"></i>
                    <h3>学生总数</h3>
                    <p>${totalStudents}</p>
                </div>
                <div class="stat-card">
                    <i class="fas fa-users"></i>
                    <h3>班级数量</h3>
                    <p>${totalClasses}</p>
                </div>
                <div class="stat-card">
                    <i class="fas fa-book"></i>
                    <h3>课程数量</h3>
                    <p>${totalCourses}</p>
                </div>
            </div>
        </div>
    </c:if>

    <c:if test="${empty sessionScope.user}">
        <div class="login-container">
            <div class="page-title" style="justify-content: center;">
                <i class="fas fa-graduation-cap" style="font-size: 3em; color: #667eea;"></i>
            </div>
            <h2>高校学生管理系统</h2>
            <p style="margin: 20px 0; color: #666;">请先登录系统</p>
            <a href="login.jsp" class="btn" style="padding: 12px 30px; font-size: 1.1em;">
                <i class="fas fa-sign-in-alt"></i> 立即登录
            </a>
        </div>
    </c:if>
</div>
</body>
</html>