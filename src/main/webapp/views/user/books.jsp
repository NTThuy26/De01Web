<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Chi tiết sách</h2>
<table border="1" cellpadding="5">
    <tr>
        <td><img src="${book.cover_image}" width="120"/></td>
        <td>
            Tiêu đề: ${book.title}<br/>
            Mã ISBN: ${book.isbn}<br/>
            Tác giả:
            <c:forEach var="a" items="${book.authors}">${a.author_name} </c:forEach><br/>
			Publisher: ${book.publisher}<br/>
			Ngày XB: ${book.publish_date}<br/>
			Quantity: ${book.quantity}<br/>
			Reviews (${fn:length(book.ratings)})
        </td>
    </tr>
</table>

<h3>Reviews</h3>
<c:forEach var="r" items="${book.ratings}">
    <p><b>${r.user.fullname}:</b> ${r.review_text}</p>
</c:forEach>

<h3>Thêm Review</h3>
<form method="post" action="review/add">
    <input type="hidden" name="bookId" value="${book.bookid}"/>
    <textarea name="reviewText" rows="3" cols="40"></textarea><br/>
    <input type="submit" value="Submit"/>
</form>
