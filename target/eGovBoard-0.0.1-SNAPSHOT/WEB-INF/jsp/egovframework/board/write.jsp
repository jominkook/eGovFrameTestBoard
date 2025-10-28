<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>게시글 작성</title>
</head>
<body>
    <h2>게시글 작성</h2>
    <form action="/board/write.do" method="post">
        <table border="1">
            <tr>
                <th>제목</th>
                <td><input type="text" name="title" required /></td>
            </tr>
            <tr>
                <th>내용</th>
                <td><textarea name="content" required></textarea></td>
            </tr>
            <tr>
                <th>작성자</th>
                <td><input type="text" name="writer" required /></td>
            </tr>
        </table>
        <br>
        <button type="submit">등록</button>
        <a href="/board/list.do">취소</a>
    </form>
</body>
</html>
