<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<div class="container mt-4" style="padding-bottom: 100px;">
<h2>Quản lý sách</h2>
<a href="book/edit">Thêm mới sách</a>
<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>Ảnh</th>
        <th>Thông tin</th>
        <th>Hành động</th>
    </tr>
    <c:forEach var="b" items="${books}">
        <tr>
            <td><img src="${b.cover_image}" width="80"></td>
            <td>
                <b>${b.title}</b><br/>
                ISBN: ${b.isbn}<br/>
                Publisher: ${b.publisher}<br/>
                Ngày XB: ${b.publish_date}<br/>
                Quantity: ${b.quantity}<br/>
                Reviews (${fn:length(b.ratings)})
            </td>
            <td>
                <a href="book/edit?id=${b.bookid}">Sửa</a> |
                <a href="book/delete?id=${b.bookid}" onclick="return confirm('Xóa?')">Xóa</a>
            </td>
        </tr>
    </c:forEach>
</table>

<c:set var="pages" value="${(total / 5) + (total % 5 == 0 ? 0 : 1)}"/>
<div>
    <c:forEach var="i" begin="1" end="${pages}">
        <a href="books?page=${i}">${i}</a>
    </c:forEach>
</div>
</div>
