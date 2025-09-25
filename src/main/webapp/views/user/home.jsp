<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="container mt-4">
    <!-- Tiêu đề chào mừng -->
    <h2 class="text-center text-primary">📚 Chào mừng đến BookStore</h2>
    <p class="text-center">Xin chào, <strong>${user.fullname}</strong>!</p>

    <!-- Nút xem tất cả books -->
    <div class="text-center mb-4">
        <a href="${pageContext.request.contextPath}/user/books" class="btn btn-lg btn-success">Xem Books</a>
    </div>
</div>
