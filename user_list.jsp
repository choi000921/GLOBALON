<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 관리(조회)</title>
<style>
  body { font-family: Arial, sans-serif; background:#f0f2f5; margin:0; }
  .header { background:#007bff; color:#fff; padding:14px 20px; display:flex; justify-content:space-between; align-items:center; }
  .wrap { max-width:1100px; margin:28px auto; background:#fff; border-radius:8px; box-shadow:0 4px 8px rgba(0,0,0,.1); padding:20px; }
  table { width:100%; border-collapse:collapse; margin-top:12px; }
  th,td { border-bottom:1px solid #eee; padding:10px 8px; text-align:left; }
  .badge { padding:2px 8px; border-radius:10px; font-size:.85rem; color:#fff; }
  .badge.admin { background:#17a2b8; }
  .badge.user  { background:#6c757d; }
  .btn { display:inline-block; padding:6px 10px; background:#6c757d; color:#fff; text-decoration:none; border-radius:4px; }
</style>
</head>
<body>
  <div class="header">
    <div><b>관리자 &raquo; 회원 관리 (조회)</b></div>
    <!-- 관리자 페이지로 돌아가기: /mypage.do 에서 관리자/사용자 분기 -->
    <div><a class="btn" href="${pageContext.request.contextPath}/mypage.do">관리자 페이지</a></div>
  </div>

  <div class="wrap">
    <table>
      <thead>
        <tr>
          <th>아이디</th>
          <th>이름</th>
          <th>이메일</th>
          <th>전화</th>
          <th>성별</th>
          <th>생년월일</th>
          <th>구분</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="u" items="${users}">
          <tr>
            <td><c:out value="${u.userId}"/></td>
            <td><c:out value="${u.userName}"/></td>
            <td><c:out value="${u.email}"/></td>
            <td><c:out value="${u.phone}"/></td>
            <td><c:out value="${u.gender}"/></td>
            <td><fmt:formatDate value="${u.birthDate}" pattern="yyyy-MM-dd"/></td>
            <td>
              <span class="badge ${u.isadmin == 1 ? 'admin' : 'user'}">
                ${u.isadmin == 1 ? '관리자' : '사용자'}
              </span>
            </td>
          </tr>
        </c:forEach>

        <c:if test="${empty users}">
          <tr><td colspan="7" style="color:#888">회원 데이터가 없습니다.</td></tr>
        </c:if>
      </tbody>
    </table>
  </div>
</body>
</html>
