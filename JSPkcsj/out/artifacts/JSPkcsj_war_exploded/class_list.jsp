<%--
  Created by IntelliJ IDEA.
  User: TR
  Date: 2025/11/11/0011
  Time: 10:28
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>班级管理</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<div class="container">
    <div class="page-title">
        <i class="fas fa-users"></i>
        <h2>班级信息管理</h2>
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
        <a href="#addForm" class="btn add-link">
            <i class="fas fa-plus-circle"></i> 添加班级
        </a>
        <a href="StudentListServlet" class="btn">
            <i class="fas fa-user-graduate"></i> 去添加学生
        </a>
    </div>

    <%-- 添加搜索框 --%>
    <div class="search-container">
        <form action="ClassListServlet" method="get">
            <div style="display: flex; gap: 8px; align-items: center; width: 100%;">
                <!-- 搜索输入框 - 调整宽度 -->
                <div style="position: relative; flex: 0 0 400px;"> <!-- 修改这里 -->
                    <i class="fas fa-search" style="position: absolute; left: 15px; top: 50%; transform: translateY(-50%); color: #7f8c8d; z-index: 1;"></i>
                    <input type="text" name="search" placeholder="输入班级名称、院系或辅导员搜索..."
                           value="${searchKeyword}"
                           style="padding-left: 40px; width: 100%; height: 44px; border: 2px solid #bdc3c7; border-radius: 8px; font-size: 1em; background: #f8f9fa;">
                </div>

                <!-- 按钮容器 - 调整间距 -->
                <div style="display: flex; gap: 8px; align-items: center; margin-left: 0;"> <!-- 修改这里：gap: 8px -->
                    <button type="submit" class="btn" style="height: 44px; min-width: 90px; padding: 0 15px;">
                        <i class="fas fa-search"></i> 搜索
                    </button>
                    <a href="ClassListServlet" class="btn" style="height: 44px; min-width: 100px; padding: 0 15px;">
                        <i class="fas fa-list"></i> 显示全部
                    </a>
                </div>
            </div>
        </form>
    </div>

    <div class="table-container" id="table-container">
        <c:if test="${not empty searchKeyword}">
            <div style="margin-bottom: 15px; padding: 10px; background: #e3f2fd; border-radius: 5px; border-left: 4px solid #2196f3;">
                <i class="fas fa-info-circle"></i>
                搜索 "<strong>${searchKeyword}</strong>" 的结果，共找到 <strong>${classList.size()}</strong> 个班级
                <a href="ClassListServlet" style="margin-left: 10px; color: #1976d2;">
                    <i class="fas fa-times"></i> 清除搜索
                </a>
            </div>
        </c:if>
        <table>
            <thead>
            <tr>
                <th><i class="fas fa-hashtag"></i> ID</th>
                <th><i class="fas fa-users"></i> 班级名称</th>
                <th><i class="fas fa-building"></i> 所属院系</th>
                <th><i class="fas fa-user-tie"></i> 辅导员</th>
                <th><i class="fas fa-cogs"></i> 操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${classList}" var="cls">
                <tr>
                    <td>${cls.id}</td>
                    <td>${cls.className}</td>
                    <td>${cls.department}</td>
                    <td>${cls.counselor}</td>
                    <td class="action-links">
                        <a href="ClassDeleteServlet?id=${cls.id}" class="delete-link" onclick="return confirm('确定删除吗？')">
                            <i class="fas fa-trash"></i> 删除
                        </a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>

    <%-- 统一分页控件 --%>
    <c:if test="${totalPages > 1}">
        <div class="pagination-container">
            <div class="pagination-info">
                共 <strong>${totalCount}</strong> 个班级，第 <strong>${currentPage}</strong> 页/共 <strong>${totalPages}</strong> 页
                <c:if test="${not empty searchKeyword}">
                    - 搜索: "<strong>${searchKeyword}</strong>"
                </c:if>
            </div>

            <div class="pagination-controls">
                    <%-- 上一页 --%>
                <c:choose>
                    <c:when test="${currentPage > 1}">
                        <c:url value="ClassListServlet" var="prevPage">
                            <c:param name="page" value="${currentPage - 1}"/>
                            <c:if test="${not empty searchKeyword}">
                                <c:param name="search" value="${searchKeyword}"/>
                            </c:if>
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
                                <c:url value="ClassListServlet" var="pageUrl">
                                    <c:param name="page" value="${i}"/>
                                    <c:if test="${not empty searchKeyword}">
                                        <c:param name="search" value="${searchKeyword}"/>
                                    </c:if>
                                </c:url>
                                <a href="${pageUrl}#table-container" class="pagination-btn">${i}</a>
                            </c:otherwise>
                        </c:choose>
                    </c:if>
                </c:forEach>

                    <%-- 下一页 --%>
                <c:choose>
                    <c:when test="${currentPage < totalPages}">
                        <c:url value="ClassListServlet" var="nextPage">
                            <c:param name="page" value="${currentPage + 1}"/>
                            <c:if test="${not empty searchKeyword}">
                                <c:param name="search" value="${searchKeyword}"/>
                            </c:if>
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
                    <form action="ClassListServlet" method="get" onsubmit="return validatePageJump(${totalPages})">
                        <input type="number" name="page" id="jumpPage" min="1" max="${totalPages}"
                               placeholder="页码" required>
                        <c:if test="${not empty searchKeyword}">
                            <input type="hidden" name="search" value="${searchKeyword}">
                        </c:if>
                        <button type="submit" class="jump-btn" style="margin:0;">
                            <i class="fas fa-arrow-right"></i> 跳转
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </c:if>

    <div class="form-container" id="addForm">
        <div class="page-title">
            <i class="fas fa-plus-circle"></i>
            <h3>添加新班级</h3>
        </div>
        <form action="ClassAddServlet" method="post">
            <table style="background:transparent; border:none; width: auto; margin: 0;">
                <tr>
                    <td style="padding-right: 10px; font-weight: 600; color: #2c3e50; white-space: nowrap;">
                        班级名称:
                    </td>
                    <td>
                        <input type="text" name="className" required placeholder="请输入班级名称"
                               style="width: 300px; padding: 10px 12px;">
                    </td>
                </tr>
                <tr>
                    <td style="padding-right: 10px; font-weight: 600; color: #2c3e50; white-space: nowrap;">
                        所属院系:
                    </td>
                    <td>
                        <input type="text" name="department" required placeholder="请输入所属院系"
                               style="width: 300px; padding: 10px 12px;">
                    </td>
                </tr>
                <tr>
                    <td style="padding-right: 10px; font-weight: 600; color: #2c3e50; white-space: nowrap;">
                        辅导员:
                    </td>
                    <td>
                        <input type="text" name="counselor" required placeholder="请输入辅导员姓名"
                               style="width: 300px; padding: 10px 12px;">
                    </td>
                </tr>
                <tr>
                    <td colspan="2" style="padding-top: 20px;">
                        <button type="submit" class="btn"><i class="fas fa-plus"></i> 添加班级</button>
                        <a href="index" class="btn"><i class="fas fa-home"></i> 返回首页</a>
                    </td>
                </tr>
            </table>
        </form>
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