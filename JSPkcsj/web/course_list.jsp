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
    <title>课程管理</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<div class="container">
    <div class="page-title">
        <i class="fas fa-book"></i>
        <h2>课程信息管理</h2>
    </div>

    <div class="nav-menu">
        <a href="index"><i class="fas fa-home"></i>首页</a>
        <a href="StudentListServlet"><i class="fas fa-user-graduate"></i>学生管理</a>
        <a href="ClassListServlet"><i class="fas fa-users"></i>班级管理</a>
        <a href="CourseListServlet"><i class="fas fa-book"></i>课程管理</a>
        <a href="ScoreListServlet"><i class="fas fa-chart-bar"></i>成绩管理</a>
        <a href="StatisticsServlet"><i class="fas fa-chart-pie"></i>数据统计</a>
    </div>

    <div class="action-buttons">
        <a href="course_add.jsp" class="btn add-link">
            <i class="fas fa-plus"></i> 添加课程
        </a>
    </div>

    <div class="table-container" id="table-container">
        <%-- 显示删除消息 --%>
        <c:if test="${not empty sessionScope.deleteSuccess}">
            <div class="success">
                <i class="fas fa-check-circle"></i> ${sessionScope.deleteSuccess}
                <c:remove var="deleteSuccess" scope="session"/>
            </div>
        </c:if>

        <c:if test="${not empty sessionScope.deleteError}">
            <div class="error">
                <i class="fas fa-exclamation-circle"></i> ${sessionScope.deleteError}
                <c:remove var="deleteError" scope="session"/>
            </div>
        </c:if>
        <table>
            <thead>
            <tr>
                <th><i class="fas fa-hashtag"></i> ID</th>
                <th><i class="fas fa-book"></i> 课程名称</th>
                <th><i class="fas fa-chalkboard-teacher"></i> 授课教师</th>
                <th><i class="fas fa-star"></i> 学分</th>
                <th><i class="fas fa-clock"></i> 上课时间</th>
                <th><i class="fas fa-cogs"></i> 操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${courseList}" var="course">
                <tr>
                    <td>${course.id}</td>
                    <td>${course.courseName}</td>
                    <td>${course.teacher}</td>
                    <td>
                        <span style="color: #e67e22; font-weight: bold;">${course.credit}</span> 学分
                    </td>
                    <td>${course.courseTime}</td>
                    <td class="action-links">
                        <a href="CourseEditServlet?id=${course.id}" class="edit-link">
                            <i class="fas fa-edit"></i> 编辑
                        </a>
                        <a href="CourseDeleteServlet?id=${course.id}&page=${currentPage}" class="delete-link"
                           onclick="return confirm('确定删除课程 ${course.courseName} 吗？')">
                            <i class="fas fa-trash"></i> 删除
                        </a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>

        <%-- 统一分页控件 --%>
        <c:if test="${totalPages > 1}">
            <div class="pagination-container">
                <div class="pagination-info">
                    共 <strong>${totalCount}</strong> 门课程，第 <strong>${currentPage}</strong> 页/共 <strong>${totalPages}</strong> 页
                </div>

                <div class="pagination-controls">
                        <%-- 上一页 --%>
                    <c:choose>
                        <c:when test="${currentPage > 1}">
                            <c:url value="CourseListServlet" var="prevPage">
                                <c:param name="page" value="${currentPage - 1}"/>
                            </c:url>
                            <a href="${prevPage}#table-container" class="pagination-btn">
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
                    <c:forEach begin="1" end="${totalPages}" var="i">
                        <c:if test="${(i >= currentPage - 2 && i <= currentPage + 2) || i == 1 || i == totalPages}">
                            <c:if test="${(i == currentPage - 3 && currentPage > 4) || (i == currentPage + 3 && currentPage < totalPages - 3)}">
                                <span class="pagination-ellipsis">...</span>
                            </c:if>
                            <c:choose>
                                <c:when test="${i == currentPage}">
                                    <span class="pagination-btn current">${i}</span>
                                </c:when>
                                <c:otherwise>
                                    <c:url value="CourseListServlet" var="pageUrl">
                                        <c:param name="page" value="${i}"/>
                                    </c:url>
                                    <a href="${pageUrl}#table-container" class="pagination-btn">${i}</a>
                                </c:otherwise>
                            </c:choose>
                        </c:if>
                    </c:forEach>

                        <%-- 下一页 --%>
                    <c:choose>
                        <c:when test="${currentPage < totalPages}">
                            <c:url value="CourseListServlet" var="nextPage">
                                <c:param name="page" value="${currentPage + 1}"/>
                            </c:url>
                            <a href="${nextPage}#table-container" class="pagination-btn">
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
                        <form action="CourseListServlet" method="get" onsubmit="return validatePageJump(${totalPages})">
                            <input type="number" name="page" id="jumpPage" min="1" max="${totalPages}"
                                   placeholder="页码" required>
                            <button type="submit" class="jump-btn" style="margin:0;">
                                <i class="fas fa-arrow-right"></i> 跳转
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </c:if>

        <c:if test="${empty courseList}">
            <div style="text-align: center; padding: 40px; color: #7f8c8d;">
                <i class="fas fa-book" style="font-size: 3em; margin-bottom: 15px;"></i>
                <p>暂无课程数据，请先添加课程</p>
                <a href="course_add.jsp" class="btn add-link" style="margin-top: 15px;">
                    <i class="fas fa-plus"></i> 添加课程
                </a>
            </div>
        </c:if>
    </div>
</div>
</body>
</html>

<script>
    function validatePageJump(totalPages) {
        const pageInput = document.getElementById('jumpPage');
        const page = parseInt(pageInput.value);

        if (isNaN(page) || page < 1 || page > totalPages) {
            alert('请输入有效的页码 (1 - ' + totalPages + ')');
            pageInput.focus();
            pageInput.select();
            return false;
        }
        return true;
    }
</script>