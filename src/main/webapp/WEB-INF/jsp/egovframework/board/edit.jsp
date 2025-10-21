<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>게시글 수정</title>
</head>
<body>
    <h2>게시글 수정</h2>
    <form action="/board/edit.do" method="post">
        <input type="hidden" name="id" value="${board.id}" />
        <table border="1">
            <tr>
                <th>제목</th>
                <td><input type="text" name="title" value="${board.title}" required /></td>
            </tr>
            <tr>
                <th>내용</th>
                <td><textarea name="content" required>${board.content}</textarea></td>
            </tr>
            <tr>
                <th>작성자</th>
                <td><input type="text" name="writer" value="${board.writer}" required /></td>
            </tr>
        </table>
        <br>
        <button type="submit">수정</button>
        <a href="/board/list.do">취소</a>
    </form>
</body>
</html>
