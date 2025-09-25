<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title><sitemesh:write property='title' default='Trang quản lý' /></title>
</head>
<body>

	<%@ include file="/commons/header.jsp" %>
	<hr>
		<sitemesh:write property="body"/>
	<%@ include file="/commons/footer.jsp" %>

</body>
</html>
