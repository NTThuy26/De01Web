<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="container mt-4">
    <h2 class="text-center text-primary">Đăng ký tài khoản</h2>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/register" method="post" class="w-50 mx-auto">
        <div class="mb-3">
            <label>Họ tên</label>
            <input type="text" name="fullname" class="form-control" required/>
        </div>
        <div class="mb-3">
            <label>Email</label>
            <input type="email" name="email" class="form-control" required/>
        </div>
        <div class="mb-3">
            <label>Số điện thoại</label>
            <input type="text" name="phone" class="form-control" required/>
        </div>
        <div class="mb-3">
            <label>Mật khẩu</label>
            <input type="password" name="passwd" class="form-control" required/>
        </div>
        <button type="submit" class="btn btn-success">Đăng ký</button>
        <a href="${pageContext.request.contextPath}/login" class="btn btn-link">Đã có tài khoản? Đăng nhập</a>
    </form>
</div>
