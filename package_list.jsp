<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8"><title>여행 상품 확인</title>
<style>
  body{font-family:Arial;background:#f0f2f5;margin:0}
  .header{background:#007bff;color:#fff;padding:14px 20px;display:flex;justify-content:space-between}
  .wrap{max-width:1200px;margin:28px auto;background:#fff;border-radius:8px;box-shadow:0 4px 8px rgba(0,0,0,.1);padding:20px}
  .btn{display:inline-block;padding:8px 12px;background:#28a745;color:#fff;text-decoration:none;border-radius:4px}
  .btn2{display:inline-block;padding:6px 10px;background:#6c757d;color:#fff;text-decoration:none;border-radius:4px}
  table{width:100%;border-collapse:collapse;margin-top:12px} th,td{border-bottom:1px solid #eee;padding:10px 8px;text-align:left}
  .flash{margin:12px 0;padding:10px;background:#eaf9ea;border:1px solid #bfe5bf;color:#2c662d;border-radius:6px}
</style>
</head>
<body>
  <div class="header">
    <div><b>관리자 &raquo; 여행 상품 확인</b></div>
    <div>
      <a class="btn" href="${pageContext.request.contextPath}/admin/package/new">+ 여행 상품 등록</a>
      <a class="btn2" href="${pageContext.request.contextPath}/mypage.do">관리자 페이지</a>
    </div>
  </div>
  <div class="wrap">
    <c:if test="${not empty sessionScope.flash}">
      <div class="flash">${sessionScope.flash}</div>
      <c:remove var="flash" scope="session"/>
    </c:if>

    <table>
      <thead><tr><th>ID</th><th>상품명</th><th>국가</th><th>도시</th><th>이미지</th><th>일정</th></tr></thead>
      <tbody>
        <c:forEach var="p" items="${list}">
          <tr>
            <td>${p.pkgId}</td>
            <td>${p.pkgName}</td>
            <td>${p.tripCountry}</td>
            <td>${p.tripCity}</td>
            <td>
  				<c:if test="${not empty p.image}">
    			<img src="${pageContext.request.contextPath}${p.image}" alt="" style="height:36px;">
  				</c:if>
			</td>
            <td>
              <a class="btn2" href="${pageContext.request.contextPath}/admin/trip/list?pkgId=${p.pkgId}">일정 확인</a>
              <a class="btn2" href="${pageContext.request.contextPath}/admin/trip/new?pkgId=${p.pkgId}">일정 등록</a>
            </td>
          </tr>
        </c:forEach>
        <c:if test="${empty list}">
          <tr><td colspan="6" style="color:#888">등록된 상품이 없습니다.</td></tr>
        </c:if>
      </tbody>
    </table>
  </div>
</body>
</html>
