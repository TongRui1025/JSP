<%--
  Created by IntelliJ IDEA.
  User: TR
  Date: 2025/11/11/0011
  Time: 9:55
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>添加学生</title>
  <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<div class="container">
  <div class="page-title">
    <i class="fas fa-user-plus"></i>
    <h2>添加学生信息</h2>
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
    <form action="StudentAddServlet" method="post">
      <div class="form-group">
        <label for="sno"><i class="fas fa-id-card"></i> 学号:</label>
        <input type="text" id="sno" name="sno" class="form-control" required placeholder="请输入学号">
      </div>

      <div class="form-group">
        <label for="name"><i class="fas fa-user"></i> 姓名:</label>
        <input type="text" id="name" name="name" class="form-control" required placeholder="请输入学生姓名">
      </div>

      <div class="form-group">
        <label><i class="fas fa-venus-mars"></i> 性别:</label>
        <div style="display: flex; gap: 20px; margin-top: 8px;">
          <label style="display: flex; align-items: center; gap: 8px;">
            <input type="radio" name="gender" value="男" checked>
            <i class="fas fa-male"></i> 男
          </label>
          <label style="display: flex; align-items: center; gap: 8px;">
            <input type="radio" name="gender" value="女">
            <i class="fas fa-female"></i> 女
          </label>
        </div>
      </div>

      <div class="form-group">
        <label for="classId"><i class="fas fa-users"></i> 班级:</label>
        <select id="classId" name="classId" class="form-control form-select" required>
          <option value="">--请选择班级--</option>
          <c:forEach items="${classList}" var="clazz">
            <option value="${clazz.id}">${clazz.className} - ${clazz.department}</option>
          </c:forEach>
        </select>
        <c:if test="${empty classList}">
          <div class="invalid-feedback">
            <i class="fas fa-exclamation-triangle"></i>
            暂无班级数据，请先<a href="ClassListServlet" style="color: #3498db;">添加班级</a>
          </div>
        </c:if>
      </div>

      <div class="form-group">
        <label for="phone"><i class="fas fa-phone"></i> 电话:</label>
        <input type="text" id="phone" name="phone" class="form-control" placeholder="请输入联系电话">
      </div>

      <div class="form-group">
        <label for="email"><i class="fas fa-envelope"></i> 邮箱:</label>
        <input type="email" id="email" name="email" class="form-control" placeholder="请输入邮箱地址">
      </div>

      <div class="form-actions">
        <button type="submit" class="btn"><i class="fas fa-save"></i> 添加学生</button>
        <a href="StudentListServlet" class="btn"><i class="fas fa-arrow-left"></i> 返回列表</a>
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