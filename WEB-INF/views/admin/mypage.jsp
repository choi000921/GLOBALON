<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>관리자 페이지 | GlobalOn</title>
<style>
  body { font-family: Arial, sans-serif; background:#f0f2f5; margin:0; }
  .header { background:#007bff; color:#fff; padding:14px 20px; display:flex; justify-content:space-between; align-items:center; }
  .header h1 { margin:0; font-size:1.6rem; }
  .nav a { color:#fff; text-decoration:none; margin-left:18px; font-weight:bold; }
  .nav a:hover { text-decoration:underline; }
  .wrap { max-width:900px; margin:28px auto; background:#fff; border-radius:8px; box-shadow:0 4px 8px rgba(0,0,0,.1); padding:28px; }
  .cards { display:grid; grid-template-columns:1fr 1fr; gap:16px; }
  .card { border:1px solid #eee; border-radius:8px; padding:18px; }
  .card h3 { margin:0 0 8px; }
  .card p { margin:0 0 12px; color:#666; }
  .btn { display:inline-block; padding:8px 12px; background:#007bff; color:#fff; text-decoration:none; border-radius:6px; }
  .btn.secondary { background:#6c757d; }
</style>
</head>
<body>
  <div class="header">
    <h1>GLOBAL ON — 관리자 페이지</h1>
    <div class="nav">
      <a href="${pageContext.request.contextPath}/">홈</a>
      <a href="${pageContext.request.contextPath}/logout.do">로그아웃</a>
    </div>
  </div>

  <div class="wrap">
    <div class="cards">
      <div class="card">
        <h3>여행 상품 등록</h3>
        <p>새로운 패키지를 등록</p>
        <a class="btn" href="${pageContext.request.contextPath}/admin/package/new">등록하러 가기</a>
      </div>

      <div class="card">
        <h3>여행 상품 확인</h3>
        <p>등록된 패키지 목록을 보고, 각 패키지를 수정/확인</p>
        <a class="btn" href="${pageContext.request.contextPath}/admin/package/list">목록 보러 가기</a>
      </div>

      <div class="card">
        <h3>예약 확인</h3>
        <p>전체 예약 현황 확인</p>
        <a class="btn secondary" href="${pageContext.request.contextPath}/admin/reservation/list">예약 보러 가기</a>
      </div>

      <div class="card">
        <h3>회원 관리</h3>
        <p>회원 목록/권한을 확인</p>
        <a class="btn secondary" href="${pageContext.request.contextPath}/admin/user/list">회원 보러 가기</a>
      </div>
    </div>
  </div>
</body>
</html>
