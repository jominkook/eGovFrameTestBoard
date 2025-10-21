<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>게시글 상세보기</title>
</head>
<body>
    <h2>게시글 상세보기</h2>
    <table border="1">
        <tr>
            <th>번호</th>
            <td>${board.id}</td>
        </tr>
        <tr>
            <th>제목</th>
            <td>${board.title}</td>
        </tr>
        <tr>
            <th>내용</th>
            <td>${board.content}</td>
        </tr>
        <tr>
            <th>작성자</th>
            <td>${board.writer}</td>
        </tr>
        <tr>
            <th>등록일</th>
            <td>${board.regDate}</td>
        </tr>
    </table>
    <br>
    <a href="/board/list.do">목록으로</a>
    <a href="/board/edit/${board.id}.do">수정</a>
    <form action="/board/delete/${board.id}.do" method="post" style="display:inline;">
        <button type="submit">삭제</button>
    </form>
</body>
</html>
