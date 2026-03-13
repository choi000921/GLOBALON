<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>마이페이지 | GlobalOn</title>
<style>
  body { font-family: Arial, sans-serif; background:#f0f2f5; margin:0; }
  .header { background:#007bff; color:#fff; padding:14px 20px; display:flex; justify-content:space-between; align-items:center; }
  .header h1 { margin:0; font-size:1.6rem; }
  .nav a { color:#fff; text-decoration:none; margin-left:18px; font-weight:bold; }
  .nav a:hover { text-decoration:underline; }
  .wrap { max-width:900px; margin:28px auto; background:#fff; border-radius:8px; box-shadow:0 4px 8px rgba(0,0,0,.1); padding:28px; }
  h2 { margin:0 0 14px; }
  hr { border:none; border-top:1px solid #ddd; margin:12px 0 24px; }
  .grid { display:grid; grid-template-columns:180px 1fr; row-gap:14px; column-gap:18px; margin-bottom:22px; }
  .label { color:#666; text-align:right; padding-right:8px; }
  .value { color:#222; text-align:left; }
  .section-title { font-weight:bold; margin-top:10px; margin-bottom:8px; }
  table { width:100%; border-collapse:collapse; margin-top:8px; }
  th, td { border-bottom:1px solid #eee; padding:10px 8px; text-align:left; }
  th { color:#666; font-weight:600; }
  .index { width:40px; text-align:right; color:#888; }
  .right { text-align:right; }
  .danger { position:fixed; right:32px; bottom:32px; background:#6c757d; color:#fff; border:none; padding:10px 14px; border-radius:4px; cursor:pointer; }
  .danger:hover { opacity:.9; }
  .empty { color:#888; padding:16px 0; }
</style>
</head>
<body>
  <div class="header">
    <h1>GLOBAL ON</h1>
    <div class="nav">
      <a href="${pageContext.request.contextPath}/">홈</a>
      <a href="${pageContext.request.contextPath}/productList.do">여행 상품</a>
      <a href="${pageContext.request.contextPath}/logout.do">로그아웃</a>
    </div>
  </div>

  <div class="wrap">
    <h2>회원 정보</h2>
    <hr>
    <div class="grid">
      <div class="label">회원 등급</div>
      <div class="value">일반회원</div>
      <div class="label">회원 아이디</div>
      <div class="value">${sessionScope.loginUser.userId}</div>
      <div class="label">회원 성명</div>
      <div class="value">${sessionScope.loginUser.userName}</div>
      <div class="label">회원 이메일</div>
      <div class="value">${sessionScope.loginUser.email}</div>
      <div class="label">회원 전화번호</div>
      <div class="value">${sessionScope.loginUser.phone}</div>
    </div>

    <div class="section-title">예약 현황</div>

    <c:if test="${empty reservations}">
      <div class="empty">예약 내역이 없습니다.</div>
    </c:if>

    <c:if test="${not empty reservations}">
      <table>
        <thead>
          <tr>
            <th class="index">#</th>
            <th>패키지 제목</th>
            <th>일정</th>
            <th>나라/도시</th>
            <th class="right">예약 인원 수</th>
            <th class="right">총 가격</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="r" items="${reservations}" varStatus="st">
            <tr>
              <td class="index">${st.index + 1}.</td>
              <td>${r.packageTitle}</td>
              <td>
                <fmt:formatDate value="${r.departDate}" pattern="yyyy-MM-dd"/> ~
                <fmt:formatDate value="${r.returnDate}" pattern="yyyy-MM-dd"/>
              </td>
              <td>${r.region}</td>
              <td class="right">${r.peopleCount}</td>
              <td class="right"><fmt:formatNumber value="${r.totalPrice}" type="number"/></td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </c:if>
  </div>

  <form action="${pageContext.request.contextPath}/member/delete.do" method="post"
        onsubmit="return confirm('정말 탈퇴하시겠습니까?');">
    <button type="submit" class="danger">회원 탈퇴</button>
  </form>
</body>
</html>
