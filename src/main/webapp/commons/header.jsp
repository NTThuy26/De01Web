<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <style>
        .navbar {
            background-color: #007BFF;
            color: #fff;
            padding: 12px 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .navbar h1 {
            margin: 0;
            font-size: 20px;
        }
        .navbar a {
            color: #fff;
            margin-left: 15px;
            text-decoration: none;
        }
        .navbar a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<div class="navbar">
    <h1>📚 Book Manager</h1>
    <div>
        <!-- Trang Chủ -->
        <c:choose>
            <c:when test="${not empty sessionScope.user and sessionScope.user.admin}">
                <a href="${pageContext.request.contextPath}/admin/home">Trang Chủ</a>
            </c:when>
            <c:when test="${not empty sessionScope.user}">
                <a href="${pageContext.request.contextPath}/user/home">Trang Chủ</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/home">Trang Chủ</a>
            </c:otherwise>
        </c:choose>

        <!-- Sản phẩm -->
		<c:choose>
		    <c:when test="${not empty sessionScope.user and sessionScope.user.admin}">
		        <a href="${pageContext.request.contextPath}/admin/books">Sản phẩm</a>
		    </c:when>
		    <c:otherwise>
		        <a href="${pageContext.request.contextPath}/user/books">Sản phẩm</a>
		    </c:otherwise>
		</c:choose>

        <!-- Nếu chưa login thì hiện Đăng nhập -->
        <c:if test="${empty sessionScope.user}">
            <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
        </c:if>

        <!-- Nếu đã login thì hiện Logout -->
        <c:if test="${not empty sessionScope.user}">
            <a href="${pageContext.request.contextPath}/logout">Logout</a>
        </c:if>

        <!-- Nếu user là admin thì hiện thêm Trang quản trị -->
        <c:if test="${not empty sessionScope.user and sessionScope.user.admin}">
            <a href="${pageContext.request.contextPath}/admin/home">Trang quản trị</a>
        </c:if>
    </div>
</div>
</body>
</html>
