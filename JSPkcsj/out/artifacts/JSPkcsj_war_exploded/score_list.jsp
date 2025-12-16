<%--
  Created by IntelliJ IDEA.
  User: TR
  Date: 2025/11/11/0011
  Time: 11:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>成绩管理</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<div class="container">
    <div class="page-title">
        <i class="fas fa-chart-bar"></i>
        <h2>成绩管理</h2>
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
        <a href="ScoreAddServlet" class="btn add-link">
            <i class="fas fa-plus"></i> 录入成绩
        </a>
    </div>

    <div class="table-container" id="table-container">
        <c:if test="${not empty success}">
            <div class="success" style="margin-bottom: 15px;">
                <i class="fas fa-check-circle"></i> ${success}
            </div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="error" style="margin-bottom: 15px;">
                <i class="fas fa-exclamation-circle"></i> ${error}
            </div>
        </c:if>
        <table>
            <thead>
            <tr>
                <th><i class="fas fa-hashtag"></i> ID</th>
                <th><i class="fas fa-user-graduate"></i> 学生姓名</th>
                <th><i class="fas fa-book"></i> 课程名称</th>
                <th><i class="fas fa-graduation-cap"></i> 成绩</th>
                <th><i class="fas fa-cogs"></i> 操作</th>
            </tr>
            </thead>
            <tbody>
            <c:choose>
                <c:when test="${empty scoreList}">
                    <tr>
                        <td colspan="5" class="no-data-placeholder">暂无成绩数据</td>
                    </tr>
                </c:when>
                <c:otherwise>
                    <c:forEach items="${scoreList}" var="score">
                        <tr>
                            <td>${score.id}</td>
                            <td>${score.studentName}</td>
                            <td>${score.courseName}</td>
                            <td>
                                <span class="${score.score >= 60 ? 'score-pass' : 'score-fail'}">${score.score}</span>
                            </td>
                            <td class="action-links">
                                <a href="ScoreEditServlet?id=${score.id}" class="edit-link">
                                    <i class="fas fa-edit"></i> 编辑
                                </a>
                                <a href="ScoreDeleteServlet?id=${score.id}" class="delete-link"
                                   onclick="return confirm('确定删除这条成绩记录吗？')">
                                    <i class="fas fa-trash"></i> 删除
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
            </tbody>
        </table>

        <%-- 统一分页控件 --%>
        <c:if test="${totalPages > 1}">
            <div class="pagination-container">
                <div class="pagination-info">
                    共 <strong>${totalCount}</strong> 条成绩记录，第 <strong>${currentPage}</strong> 页/共 <strong>${totalPages}</strong> 页
                </div>

                <div class="pagination-controls">
                        <%-- 上一页 --%>
                    <c:choose>
                        <c:when test="${currentPage > 1}">
                            <a href="ScoreListServlet?page=${currentPage - 1}#table-container" class="pagination-btn">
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
                                    <a href="ScoreListServlet?page=${i}#table-container" class="pagination-btn">${i}</a>

                                </c:otherwise>
                            </c:choose>
                        </c:if>
                    </c:forEach>

                        <%-- 下一页 --%>
                    <c:choose>
                        <c:when test="${currentPage < totalPages}">
                            <a href="ScoreListServlet?page=${currentPage + 1}#table-container" class="pagination-btn">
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
                        <form action="ScoreListServlet" method="get" onsubmit="return validatePageJump(${totalPages})">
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
    </div>

    <div style="text-align: center; margin-top: 20px;">
        <a href="index" class="btn"><i class="fas fa-home"></i> 返回首页</a>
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