<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8"><title>일정 등록</title>
<style>
  body{font-family:Arial;background:#f0f2f5;margin:0}
  .wrap{max-width:700px;margin:28px auto;background:#fff;border-radius:8px;box-shadow:0 4px 8px rgba(0,0,0,.1);padding:20px}
  .row{display:grid;grid-template-columns:160px 1fr;gap:10px;margin-bottom:12px}
  label{font-weight:bold;color:#555;padding-top:8px}
  input[type=text],input[type=date],input[type=number]{width:100%;padding:10px;border:1px solid #ccc;border-radius:4px}
  .btn{padding:10px 16px;background:#007bff;color:#fff;border:none;border-radius:4px;cursor:pointer}
  .err{margin-bottom:12px;padding:10px;background:#f2dede;border:1px solid #ebccd1;color:#a94442;border-radius:6px}
</style>
</head>
<body>
<div class="wrap">
  <h2>일정 등록</h2>
  <c:if test="${not empty errorMessage}"><div class="err">${errorMessage}</div></c:if>

  <form method="post" action="${pageContext.request.contextPath}/admin/trip/create">
    <input type="hidden" name="pkg_id" value="${param.pkgId != null ? param.pkgId : pkg.pkgId}">
    <div class="row"><label>일정ID*</label><input type="text" name="trip_id" required value="${form.tripId}"></div>
    <div class="row"><label>출발일*</label><input type="date" name="start_date" required value="${param.start_date}"></div>
    <div class="row"><label>복귀일*</label><input type="date" name="end_date" required value="${param.end_date}"></div>
    <div class="row"><label>가격(원)*</label><input type="number" name="price" required value="${form.price}"></div>
    <div class="row"><label>정원(명)*</label><input type="number" name="max_people" required value="${form.maxPeople}"></div>

    <div style="text-align:right">
      <button class="btn" type="submit">등록</button>
      <a class="btn" style="background:#6c757d;text-decoration:none"
         href="${pageContext.request.contextPath}/admin/trip/list?pkgId=${param.pkgId != null ? param.pkgId : pkg.pkgId}">일정 확인</a>
    </div>
  </form>
</div>
</body>
</html>
