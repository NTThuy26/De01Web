<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<div class="row text-center mt-5">
<!-- Tiêu đề chào mừng -->
    <h2 class="text-center text-primary">📚 Xin chào ADMIN</h2>
    <p class="text-center"> <strong>${user.fullname}</strong>!</p>

    <div class="col-md-4">
        <a href="${pageContext.request.contextPath}/admin/books" class="btn btn-lg btn-success">Quản lý Books</a>
    </div>
    <div class="col-md-4">
        <a href="${pageContext.request.contextPath}/admin/authors" class="btn btn-lg btn-warning">Quản lý Authors</a>
    </div>
</div>
