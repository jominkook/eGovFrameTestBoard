<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c"      uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="ko" xml:lang="ko">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<link rel="stylesheet" type="text/css" href="<c:url value='/css/egovframework/sample.css'/>" />
<title>Basic Sample</title>
</head>

<body>
    <table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
        <tr>
            <td width="100%" height="100%" align="center" valign="middle" style="padding-top: 150px;">
                <table border="0" cellspacing="0" cellpadding="0">
                    <tr>
                        <td class="<spring:message code='image.errorBg' />">
                            <span style="font-family: Tahoma; font-weight: bold; color: #000000; line-height: 150%; width: 440px; height: 70px;">
                                <% Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code"); %>
                                <c:choose>
                                    <c:when test="${statusCode == 404}">
                                        <spring:message code="error.404" />
                                    </c:when>
                                    <c:when test="${statusCode == 500}">
                                        <spring:message code="error.500" />
                                    </c:when>
                                    <c:when test="${statusCode == 403}">
                                        <spring:message code="error.403" />
                                    </c:when>
                                    <c:otherwise>
                                        알 수 없는 오류가 발생했습니다.
                                    </c:otherwise>
                                </c:choose>
                            </span>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>
    </table>
</body>
</html>