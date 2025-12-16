<%--
  Created by IntelliJ IDEA.
  User: TR
  Date: 2025/11/11/0011
  Time: 10:40
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>登录</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <style>
        .login-box {
            max-width: 400px;
            margin: 50px auto;
            padding: 40px 30px;
            background: white;
            border-radius: 15px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.1);
            text-align: center;
        }
        .login-box table {
            margin: 0 auto;
            width: 100%;
        }
        .login-box input[type="text"], .login-box input[type="password"] {
            width: 100%;
            padding: 12px 15px;
            margin: 8px 0;
            border: 2px solid #e1e5e9;
            border-radius: 8px;
            font-size: 1em;
            transition: all 0.3s ease;
        }
        .login-box input[type="text"]:focus, .login-box input[type="password"]:focus {
            border-color: #3498db;
            box-shadow: 0 0 0 3px rgba(52, 152, 219, 0.1);
            outline: none;
        }
        .login-box input[type="submit"] {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 12px 30px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 1em;
            font-weight: 600;
            width: 100%;
            margin-top: 15px;
            transition: all 0.3s ease;
        }
        .login-box input[type="submit"]:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0,0,0,0.2);
        }
        .h2-center{
            text-align: center;
            margin-bottom: 30px;
            color: #2c3e50;
        }
        .login-icon {
            font-size: 3em;
            color: #667eea;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
<div class="login-box">
    <div class="login-icon">
        <i class="fas fa-graduation-cap"></i>
    </div>
    <h2 class="h2-center">高校学生管理系统</h2>
    <form action="LoginServlet" method="post">
        <table>
            <tr>
                <td>
                    <div style="position: relative;">
                        <i class="fas fa-user" style="position: absolute; left: 15px; top: 50%; transform: translateY(-50%); color: #7f8c8d;"></i>
                        <input type="text" name="username" required placeholder="请输入用户名" style="padding-left: 40px;">
                    </div>
                </td>
            </tr>
            <tr>
                <td>
                    <div style="position: relative;">
                        <i class="fas fa-lock" style="position: absolute; left: 15px; top: 50%; transform: translateY(-50%); color: #7f8c8d;"></i>
                        <input type="password" name="password" required placeholder="请输入密码" style="padding-left: 40px;">
                    </div>
                </td>
            </tr>
            <tr>
                <td>
                    <input type="submit" value="登录系统">
                </td>
            </tr>
        </table>
        <c:if test="${not empty error}">
            <div class="error" style="color: #e74c3c; text-align:center; margin-top:15px; padding: 10px; background: #ffeaea; border-radius: 5px;">
                <i class="fas fa-exclamation-circle"></i> ${error}
            </div>
        </c:if>
    </form>
</div>
</body>
</html>