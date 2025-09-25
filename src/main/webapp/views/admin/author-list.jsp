<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="container mt-4" style="padding-bottom: 100px;">
    <h2>Danh sách Tác giả</h2>
    <a href="${pageContext.request.contextPath}/admin/authors?action=new" class="btn btn-success mb-3">Thêm tác giả</a>
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>ID</th><th>Tên</th><th>Ngày sinh</th><th>Hành động</th>
            </tr>
        </thead>
        <tbody>
        <c:forEach var="a" items="${authors}">
            <tr>
                <td>${a.author_id}</td>
                <td>${a.author_name}</td>
                <td>${a.date_of_birth}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/admin/authors?action=edit&id=${a.author_id}" class="btn btn-warning btn-sm">Sửa</a>
                    <a href="${pageContext.request.contextPath}/admin/authors?action=delete&id=${a.author_id}" class="btn btn-danger btn-sm">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <!-- Phân trang -->
    <nav aria-label="Page navigation">
        <ul class="pagination justify-content-center">
            <c:forEach var="i" begin="1" end="${totalPages}">
                <li class="page-item ${i == currentPage ? 'active' : ''}">
                    <a class="page-link" href="${pageContext.request.contextPath}/admin/authors?page=${i}">${i}</a>
                </li>
            </c:forEach>
        </ul>
    </nav>
</div>
