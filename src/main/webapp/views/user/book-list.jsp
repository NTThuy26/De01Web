<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Danh sách sách</h2>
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
                Mã ISBN: ${b.isbn}<br/>
                Tác giả: 
                <c:forEach var="a" items="${b.authors}">${a.author_name} </c:forEach><br/>
				Publisher: ${b.publisher}<br/>
				Ngày XB: ${b.publish_date}<br/>
				Quantity: ${b.quantity}<br/>
				Reviews (${fn:length(b.ratings)})
            </td>
            <td>
                <a href="book/detail?id=${b.bookid}">Chi tiết</a> |
            </td>
        </tr>
    </c:forEach>
</table>

<!-- Phân trang -->
<c:set var="pages" value="${(total / 5) + (total % 5 == 0 ? 0 : 1)}"/>
<div>
    <c:forEach var="i" begin="1" end="${pages}">
        <a href="books?page=${i}">${i}</a>
    </c:forEach>
</div>
