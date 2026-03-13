<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8"><title>일정 확인</title>
<style>
  body{font-family:Arial;background:#f0f2f5;margin:0}
  .header{background:#007bff;color:#fff;padding:14px 20px;display:flex;justify-content:space-between}
  .wrap{max-width:1000px;margin:28px auto;background:#fff;border-radius:8px;box-shadow:0 4px 8px rgba(0,0,0,.1);padding:20px}
  table{width:100%;border-collapse:collapse;margin-top:12px} th,td{border-bottom:1px solid #eee;padding:10px 8px;text-align:left}
  .btn{display:inline-block;padding:8px 12px;background:#28a745;color:#fff;text-decoration:none;border-radius:4px}
  .flash{margin:12px 0;padding:10px;background:#eaf9ea;border:1px solid #bfe5bf;color:#2c662d;border-radius:6px}
</style>
</head>
<body>
  <div class="header">
    <div><b>${pkg.pkgId}</b> - ${pkg.pkgName} &raquo; 일정 확인</div>
    <div>
      <a class="btn" href="${pageContext.request.contextPath}/admin/trip/new?pkgId=${pkg.pkgId}">+ 일정 등록</a>
      <a class="btn" style="background:#6c757d" href="${pageContext.request.contextPath}/admin/package/list">상품 목록</a>
    </div>
  </div>
  <div class="wrap">
    <c:if test="${not empty sessionScope.flash}">
      <div class="flash">${sessionScope.flash}</div>
      <c:remove var="flash" scope="session"/>
    </c:if>
    <table>
      <thead><tr><th>ID</th><th>출발</th><th>복귀</th><th>기간</th><th>가격</th><th>정원</th></tr></thead>
      <tbody>
        <c:forEach var="t" items="${trips}">
          <tr>
            <td>${t.tripId}</td>
            <td><fmt:formatDate value="${t.startDate}" pattern="yyyy-MM-dd"/></td>
            <td><fmt:formatDate value="${t.endDate}" pattern="yyyy-MM-dd"/></td>
            <td>${t.tripDays}</td>
            <td><fmt:formatNumber value="${t.price}" type="number"/></td>
            <td>${t.maxPeople}</td>
          </tr>
        </c:forEach>
        <c:if test="${empty trips}">
          <tr><td colspan="6" style="color:#888">등록된 일정이 없습니다.</td></tr>
        </c:if>
      </tbody>
    </table>
  </div>
</body>
</html>
