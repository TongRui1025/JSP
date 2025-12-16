<%--
  Created by IntelliJ IDEA.
  User: TR
  Date: 2025/11/11/0011
  Time: 10:55
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>数据统计</title>
  <link rel="stylesheet" type="text/css" href="style.css">
  <style>
    .stats-container {
      display: flex;
      flex-wrap: wrap;
      gap: 20px;
      margin: 20px 0;
    }
    .stat-card {
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      padding: 30px 20px;
      border-radius: 15px;
      box-shadow: 0 8px 25px rgba(0,0,0,0.15);
      flex: 1;
      min-width: 200px;
      text-align: center;
      color: white;
      transition: transform 0.3s ease;
    }
    .stat-card:hover {
      transform: translateY(-5px);
    }
    .stat-card h3 {
      margin: 0 0 15px 0;
      color: white;
      font-size: 1.1em;
      opacity: 0.9;
    }
    .stat-card p {
      font-size: 2.5em;
      font-weight: bold;
      margin: 0;
      text-shadow: 2px 2px 4px rgba(0,0,0,0.3);
    }
    .stat-card i {
      font-size: 2.5em;
      margin-bottom: 15px;
      opacity: 0.8;
    }

    /* 分页样式 */
    .pagination-container {
      margin-top: 20px;
      text-align: center;
    }
    .pagination {
      display: inline-flex;
      gap: 8px;
      list-style: none;
      padding: 0;
    }
    .page-link {
      display: inline-block;
      padding: 8px 16px;
      border: 1px solid #ddd;
      border-radius: 5px;
      text-decoration: none;
      color: #3498db;
      background: white;
      transition: all 0.3s ease;
    }
    .page-link:hover {
      background: #3498db;
      color: white;
      border-color: #3498db;
    }
    .page-link.current {
      background: #3498db;
      color: white;
      border-color: #3498db;
    }
  </style>
</head>
<body>
<div class="container">
  <div class="page-title">
    <i class="fas fa-chart-pie"></i>
    <h1>数据统计</h1>
  </div>

  <div class="nav-menu">
    <a href="index"><i class="fas fa-home"></i>首页</a>
    <a href="StudentListServlet"><i class="fas fa-user-graduate"></i>学生管理</a>
    <a href="ClassListServlet"><i class="fas fa-users"></i>班级管理</a>
    <a href="CourseListServlet"><i class="fas fa-book"></i>课程管理</a>
    <a href="ScoreListServlet"><i class="fas fa-chart-bar"></i>成绩管理</a>
    <a href="StatisticsServlet"><i class="fas fa-chart-pie"></i>数据统计</a>
  </div>

  <!-- 基本统计 -->
  <div class="stats-container">
    <div class="stat-card">
      <i class="fas fa-user-graduate"></i>
      <h3>学生总数</h3>
      <p>${totalStudents}</p>
    </div>
    <div class="stat-card">
      <i class="fas fa-book"></i>
      <h3>课程总数</h3>
      <p>${totalCourses}</p>
    </div>
    <div class="stat-card">
      <i class="fas fa-users"></i>
      <h3>班级总数</h3>
      <p>${totalClasses}</p>
    </div>
  </div>

  <!-- 班级人数统计 -->
  <div class="table-container" id="class-stats">
    <h2><i class="fas fa-chart-bar"></i> 各班级学生人数</h2>
    <table>
      <thead>
      <tr>
        <th><i class="fas fa-users"></i> 班级名称</th>
        <th><i class="fas fa-user-friends"></i> 学生人数</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach items="${classCount}" var="entry">
        <tr>
          <td>${entry.key}</td>
          <td><strong>${entry.value}</strong> 人</td>
        </tr>
      </c:forEach>
      </tbody>
    </table>

    <!-- 班级分页 - 移到班级统计表格后面 -->
    <c:if test="${classTotalPages > 1}">
      <div class="pagination-container">
        <div class="pagination-info">
          班级统计 - 第 <strong>${classPage}</strong> 页/共 <strong>${classTotalPages}</strong> 页
        </div>

        <div class="pagination-controls">
            <%-- 上一页 --%>
          <c:choose>
            <c:when test="${classPage > 1}">
              <a href="StatisticsServlet?classPage=${classPage - 1}&coursePage=${coursePage}#class-stats" class="pagination-btn">
                <i class="fas fa-chevron-left"></i> 上一页
              </a>
            </c:when>
            <c:otherwise>
                        <span class="pagination-btn disabled">
                            <i class="fas fa-chevron-left"></i> 上一页
                        </span>
            </c:otherwise>
          </c:choose>

            <%-- 页码 --%>
          <c:forEach begin="1" end="${classTotalPages}" var="i">
            <c:if test="${(i >= classPage - 2 && i <= classPage + 2) || i == 1 || i == classTotalPages}">
              <c:if test="${(i == classPage - 3 && classPage > 4) || (i == classPage + 3 && classPage < classTotalPages - 3)}">
                <span class="pagination-ellipsis">...</span>
              </c:if>
              <c:choose>
                <c:when test="${i == classPage}">
                  <span class="pagination-btn current">${i}</span>
                </c:when>
                <c:otherwise>
                  <a href="StatisticsServlet?classPage=${i}&coursePage=${coursePage}#class-stats" class="pagination-btn">${i}</a>
                </c:otherwise>
              </c:choose>
            </c:if>
          </c:forEach>

            <%-- 下一页 --%>
          <c:choose>
            <c:when test="${classPage < classTotalPages}">
              <a href="StatisticsServlet?classPage=${classPage + 1}&coursePage=${coursePage}#class-stats" class="pagination-btn">
                下一页 <i class="fas fa-chevron-right"></i>
              </a>
            </c:when>
            <c:otherwise>
                        <span class="pagination-btn disabled">
                            下一页 <i class="fas fa-chevron-right"></i>
                        </span>
            </c:otherwise>
          </c:choose>

            <%-- 页码跳转 --%>
          <div class="page-jump">
            <form action="StatisticsServlet" method="get" onsubmit="return validateClassPageJump(${classTotalPages})">
              <input type="number" name="classPage" id="classJumpPage" min="1" max="${classTotalPages}"
                     placeholder="页码" required>
              <input type="hidden" name="coursePage" value="${coursePage}">
              <button type="submit" class="jump-btn" style="margin:0;">
                <i class="fas fa-arrow-right"></i> 跳转
              </button>
            </form>
          </div>
        </div>
      </div>
    </c:if>
  </div>

  <!-- 成绩统计 -->
  <div class="table-container" id="course-stats">
    <h2><i class="fas fa-chart-line"></i> 课程成绩统计</h2>
    <table>
      <thead>
      <tr>
        <th><i class="fas fa-book"></i> 课程名称</th>
        <th><i class="fas fa-user-check"></i> 选课人数</th>
        <th><i class="fas fa-calculator"></i> 平均分</th>
        <th><i class="fas fa-arrow-up"></i> 最高分</th>
        <th><i class="fas fa-arrow-down"></i> 最低分</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach items="${scoreStats}" var="stats">
        <tr>
          <td>${stats[0]}</td>
          <td>${stats[1]}</td>
          <td><strong>${stats[2]}</strong></td>
          <td><span style="color: #27ae60; font-weight: bold;">${stats[3]}</span></td>
          <td><span style="color: #e74c3c; font-weight: bold;">${stats[4]}</span></td>
        </tr>
      </c:forEach>
      </tbody>
    </table>

    <!-- 课程分页 - 移到课程统计表格后面 -->
    <c:if test="${courseTotalPages > 1}">
      <div class="pagination-container">
        <div class="pagination-info">
          课程统计 - 第 <strong>${coursePage}</strong> 页/共 <strong>${courseTotalPages}</strong> 页
        </div>

        <div class="pagination-controls">
            <%-- 上一页 --%>
          <c:choose>
            <c:when test="${coursePage > 1}">
              <a href="StatisticsServlet?classPage=${classPage}&coursePage=${coursePage - 1}#course-stats" class="pagination-btn">
                <i class="fas fa-chevron-left"></i> 上一页
              </a>
            </c:when>
            <c:otherwise>
                        <span class="pagination-btn disabled">
                            <i class="fas fa-chevron-left"></i> 上一页
                        </span>
            </c:otherwise>
          </c:choose>

            <%-- 页码 --%>
          <c:forEach begin="1" end="${courseTotalPages}" var="i">
            <c:if test="${(i >= coursePage - 2 && i <= coursePage + 2) || i == 1 || i == courseTotalPages}">
              <c:if test="${(i == coursePage - 3 && coursePage > 4) || (i == coursePage + 3 && coursePage < courseTotalPages - 3)}">
                <span class="pagination-ellipsis">...</span>
              </c:if>
              <c:choose>
                <c:when test="${i == coursePage}">
                  <span class="pagination-btn current">${i}</span>
                </c:when>
                <c:otherwise>
                  <a href="StatisticsServlet?classPage=${classPage}&coursePage=${i}#course-stats" class="pagination-btn">${i}</a>
                </c:otherwise>
              </c:choose>
            </c:if>
          </c:forEach>

            <%-- 下一页 --%>
          <c:choose>
            <c:when test="${coursePage < courseTotalPages}">
              <a href="StatisticsServlet?classPage=${classPage}&coursePage=${coursePage + 1}#course-stats" class="pagination-btn">
                下一页 <i class="fas fa-chevron-right"></i>
              </a>
            </c:when>
            <c:otherwise>
                        <span class="pagination-btn disabled">
                            下一页 <i class="fas fa-chevron-right"></i>
                        </span>
            </c:otherwise>
          </c:choose>

            <%-- 页码跳转 --%>
          <div class="page-jump">
            <form action="StatisticsServlet" method="get" onsubmit="return validateCoursePageJump(${courseTotalPages})">
              <input type="number" name="coursePage" id="courseJumpPage" min="1" max="${courseTotalPages}"
                     placeholder="页码" required>
              <input type="hidden" name="classPage" value="${classPage}">
              <button type="submit" class="jump-btn" style="margin:0;">
                <i class="fas fa-arrow-right"></i> 跳转
              </button>
            </form>
          </div>
        </div>
      </div>
    </c:if>
  </div>

  <div style="text-align: center; margin-top: 20px;">
    <a href="index" class="btn"><i class="fas fa-home"></i> 返回首页</a>
  </div>
</div>
</body>
</html>

<script>
  // 统计页面专用验证函数 - 使用name属性选择器避免ID冲突
  function validateClassPageJump(totalPages) {
    const pageInput = document.querySelector('input[name="classPage"]');
    const page = parseInt(pageInput.value);

    if (isNaN(page) || page < 1 || page > totalPages) {
      alert('请输入有效的班级统计页码 (1 - ' + totalPages + ')');
      pageInput.focus();
      pageInput.select();
      return false;
    }
    return true;
  }

  function validateCoursePageJump(totalPages) {
    const pageInput = document.querySelector('input[name="coursePage"]');
    const page = parseInt(pageInput.value);

    if (isNaN(page) || page < 1 || page > totalPages) {
      alert('请输入有效的课程统计页码 (1 - ' + totalPages + ')');
      pageInput.focus();
      pageInput.select();
      return false;
    }
    return true;
  }
</script>