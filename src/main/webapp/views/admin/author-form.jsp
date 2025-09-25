<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="container mt-4">
    <h2>${author != null ? "Chỉnh sửa Tác giả" : "Thêm Tác giả mới"}</h2>
    <form method="post" action="${pageContext.request.contextPath}/admin/authors">
        <c:if test="${author != null}">
            <input type="hidden" name="author_id" value="${author.author_id}" />
        </c:if>
        <div class="mb-3">
            <label>Tên tác giả</label>
            <input type="text" name="author_name" class="form-control" value="${author != null ? author.author_name : ''}" required />
        </div>
        <div class="mb-3">
            <label>Ngày sinh</label>
            <input type="date" name="date_of_birth" class="form-control" value="${author != null && author.date_of_birth != null ? author.date_of_birth : ''}" />
        </div>
        <button type="submit" class="btn btn-primary">Lưu</button>
        <a href="${pageContext.request.contextPath}/admin/authors" class="btn btn-secondary">Hủy</a>
    </form>
</div>
