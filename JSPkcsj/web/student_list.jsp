<%--
  Created by IntelliJ IDEA.
  User: TR
  Date: 2025/11/11/0011
  Time: 9:31
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>学生列表</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
<div class="container">
    <div class="page-title">
        <i class="fas fa-user-graduate"></i>
        <h2>学生信息管理</h2>
    </div>

    <div class="nav-menu">
        <a href="index"><i class="fas fa-home"></i>首页</a>
        <a href="StudentListServlet"><i class="fas fa-user-graduate"></i>学生管理</a>
        <a href="ClassListServlet"><i class="fas fa-users"></i>班级管理</a>
        <a href="CourseListServlet"><i class="fas fa-book"></i>课程管理</a>
        <a href="ScoreListServlet"><i class="fas fa-chart-bar"></i>成绩管理</a>
        <a href="StatisticsServlet"><i class="fas fa-chart-pie"></i>数据统计</a>
    </div>

    <!-- 搜索和筛选 -->
    <div class="search-container">
        <form action="StudentListServlet" method="get">
            <div style="display: flex; gap: 15px; align-items: center; flex-wrap: nowrap;">
                <!-- 搜索框容器 -->
                <div style="position: relative; flex: 0 0 300px;"> <!-- 修改这里 -->
                    <i class="fas fa-search" style="position: absolute; left: 15px; top: 50%; transform: translateY(-50%); color: #7f8c8d; z-index: 1;"></i>
                    <input type="text" name="search" placeholder="输入学号、姓名或班级搜索..."
                           value="${searchKeyword}"
                           style="padding-left: 40px; width: 100%; height: 44px; border: 2px solid #bdc3c7; border-radius: 8px; font-size: 1em; background: #f8f9fa;">
                </div>

                <!-- 搜索按钮 - 紧挨搜索框 -->
                <div style="display: flex; gap: 8px; align-items: center; flex-shrink: 0;"> <!-- 修改这里：gap: 8px -->
                    <button type="submit" class="btn" style="height: 44px; min-width: 90px; padding: 0 15px;">
                        <i class="fas fa-search"></i> 搜索
                    </button>
                    <a href="StudentListServlet" class="btn" style="height: 44px; min-width: 100px; padding: 0 15px;">
                        <i class="fas fa-list"></i> 显示全部
                    </a>
                </div>

                <!-- 右侧：筛选部分 -->
                <div style="display: flex; gap: 8px; align-items: center; flex-shrink: 0; margin-left: auto;">
                <span style="white-space: nowrap; font-weight: 500; margin-right: 5px; font-size: 14px;">
                    <i class="fas fa-filter"></i> 按班级筛选:
                </span>
                    <select name="classId"
                            style="padding: 12px; border: 2px solid #bdc3c7; border-radius: 8px; background: #f8f9fa; font-size: 1em; min-width: 180px; height: 44px;">
                        <option value="">全部班级</option>
                        <c:forEach items="${allClasses}" var="cls">
                            <option value="${cls.id}" ${param.classId == cls.id ? 'selected' : ''}>
                                    ${cls.className}
                            </option>
                        </c:forEach>
                    </select>
                    <button type="submit" class="btn" style="height: 44px; min-width: 80px; padding: 0 15px;">
                        <i class="fas fa-filter"></i> 筛选
                    </button>
                </div>
            </div>
        </form>
    </div>

    <div class="action-buttons">
        <a href="StudentAddServlet" class="btn add-link">
            <i class="fas fa-user-plus"></i> 添加学生
        </a>
        <a href="ExportExcelServlet?search=${param.search}&classId=${param.classId}"
           class="btn"
           onclick="return checkExportData()">
            <i class="fas fa-file-excel"></i> 导出Excel
        </a>
    </div>

    <div class="table-container" id="table-container">
        <table>
            <thead>
            <tr>
                <th><i class="fas fa-id-card"></i> 学号</th>
                <th><i class="fas fa-user"></i> 姓名</th>
                <th><i class="fas fa-venus-mars"></i> 性别</th>
                <th><i class="fas fa-users"></i> 班级</th>
                <th><i class="fas fa-cogs"></i> 操作</th>
            </tr>
            </thead>
            <tbody>
            <c:choose>
                <c:when test="${empty studentList}">
                    <tr>
                        <td colspan="5" class="no-data-placeholder">暂无学生数据</td>
                    </tr>
                </c:when>
                <c:otherwise>
                    <c:forEach items="${studentList}" var="stu">
                        <!-- 正常行 -->
                    </c:forEach>
                </c:otherwise>
            </c:choose>
            <c:forEach items="${studentList}" var="stu">
                <tr>
                    <td>${stu.sno}</td>
                    <td>${stu.name}</td>
                    <td>
                        <c:choose>
                            <c:when test="${stu.gender == '男'}">
                                <i class="fas fa-male" style="color: #3498db;"></i> ${stu.gender}
                            </c:when>
                            <c:otherwise>
                                <i class="fas fa-female" style="color: #e84393;"></i> ${stu.gender}
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${stu.className}</td>
                    <td class="action-links">
                        <a href="StudentEditServlet?id=${stu.id}" class="edit-link">
                            <i class="fas fa-edit"></i> 编辑
                        </a>
                        <a href="StudentDeleteServlet?id=${stu.id}" class="delete-link"
                           onclick="return confirm('确定删除学生 ${stu.name} 吗？')">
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
                    共 <strong>${totalCount}</strong> 名学生，第 <strong>${currentPage}</strong> 页/共 <strong>${totalPages}</strong> 页
                    <c:if test="${not empty searchKeyword}">
                        - 搜索: "<strong>${searchKeyword}</strong>"
                    </c:if>
                    <c:if test="${not empty param.classId}">
                        - 班级筛选
                    </c:if>
                </div>

                <div class="pagination-controls">
                        <%-- 上一页 --%>
                    <c:choose>
                        <c:when test="${currentPage > 1}">
                            <c:url value="StudentListServlet" var="prevPage">
                                <c:param name="page" value="${currentPage - 1}"/>
                                <c:if test="${not empty searchKeyword}">
                                    <c:param name="search" value="${searchKeyword}"/>
                                </c:if>
                                <c:if test="${not empty param.classId}">
                                    <c:param name="classId" value="${param.classId}"/>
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
                                    <c:url value="StudentListServlet" var="pageUrl">
                                        <c:param name="page" value="${i}"/>
                                        <c:if test="${not empty searchKeyword}">
                                            <c:param name="search" value="${searchKeyword}"/>
                                        </c:if>
                                        <c:if test="${not empty param.classId}">
                                            <c:param name="classId" value="${param.classId}"/>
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
                            <c:url value="StudentListServlet" var="nextPage">
                                <c:param name="page" value="${currentPage + 1}"/>
                                <c:if test="${not empty searchKeyword}">
                                    <c:param name="search" value="${searchKeyword}"/>
                                </c:if>
                                <c:if test="${not empty param.classId}">
                                    <c:param name="classId" value="${param.classId}"/>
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
                        <form action="StudentListServlet" method="get" onsubmit="return validatePageJump(${totalPages})">
                            <input type="number" name="page" id="jumpPage" min="1" max="${totalPages}"
                                   placeholder="页码" required>
                            <c:if test="${not empty searchKeyword}">
                                <input type="hidden" name="search" value="${searchKeyword}">
                            </c:if>
                            <c:if test="${not empty param.classId}">
                                <input type="hidden" name="classId" value="${param.classId}">
                            </c:if>
                            <button type="submit" class="jump-btn" style="margin:0;">
                                <i class="fas fa-arrow-right"></i> 跳转
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </c:if>
    </div>
</div>
</body>

<script>
    function checkExportData() {
        const table = document.querySelector('table');
        const rows = table.querySelectorAll('tbody tr');

        if (rows.length === 0) {
            alert('没有数据可以导出！');
            return false;
        }

        return true;
    }

    // 统一的分页跳转验证函数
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
</html>