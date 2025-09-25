<%@ page contentType="text/html;charset=UTF-8" %>

<h2>${book != null ? "Sửa sách" : "Thêm mới sách"}</h2>

<form method="post" action="edit">
    <input type="hidden" name="id" value="${book.bookid}"/>
    <p>Tiêu đề: <input type="text" name="title" value="${book.title}"/></p>
    <p>ISBN: <input type="text" name="isbn" value="${book.isbn}"/></p>
    <p>Publisher: <input type="text" name="publisher" value="${book.publisher}"/></p>
    <p>Ngày XB: <input type="date" name="publish_date" value="${book.publish_date}"/></p>
    <p>Số lượng: <input type="number" name="quantity" value="${book.quantity}"/></p>
    <p><input type="submit" value="Lưu"/></p>
</form>
