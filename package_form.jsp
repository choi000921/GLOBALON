<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8"><title>여행 상품 등록</title>
<style>
  body{font-family:Arial;background:#f0f2f5;margin:0}
  .wrap{max-width:900px;margin:28px auto;background:#fff;border-radius:8px;box-shadow:0 4px 8px rgba(0,0,0,.1);padding:20px}
  .row{display:grid;grid-template-columns:180px 1fr;gap:10px;margin-bottom:12px}
  label{font-weight:bold;color:#555;padding-top:8px}
  input[type=text],textarea{width:100%;padding:10px;border:1px solid #ccc;border-radius:4px}
  .btn{padding:10px 16px;background:#007bff;color:#fff;border:none;border-radius:4px;cursor:pointer}
  .err{margin-bottom:12px;padding:10px;background:#f2dede;border:1px solid #ebccd1;color:#a94442;border-radius:6px}
</style>
</head>
<body>
<div class="wrap">
  <h2>여행 상품 등록</h2>
  <c:if test="${not empty errorMessage}"><div class="err">${errorMessage}</div></c:if>

  <form method="post" action="${pageContext.request.contextPath}/admin/package/create">
    <div class="row"><label>패키지ID*</label><input type="text" name="pkg_id" required value="${form.pkgId}"></div>
    <div class="row"><label>상품명*</label><input type="text" name="pkg_name" required value="${form.pkgName}"></div>
    <div class="row"><label>국가*</label><input type="text" name="trip_country" required value="${form.tripCountry}"></div>
    <div class="row"><label>도시*</label><input type="text" name="trip_city" required value="${form.tripCity}"></div>
    <div class="row"><label>이미지URL</label><input type="text" name="image" value="${form.image}" placeholder="country.jpg"></div>
    <hr/>
    <div class="row"><label>1일차</label><textarea name="day1" rows="2">${form.day1}</textarea></div>
    <div class="row"><label>2일차</label><textarea name="day2" rows="2">${form.day2}</textarea></div>
    <div class="row"><label>3일차</label><textarea name="day3" rows="2">${form.day3}</textarea></div>
    <div class="row"><label>4일차</label><textarea name="day4" rows="2">${form.day4}</textarea></div>
    <div class="row"><label>5일차</label><textarea name="day5" rows="2">${form.day5}</textarea></div>
    <div class="row"><label>6일차</label><textarea name="day6" rows="2">${form.day6}</textarea></div>
    <div class="row"><label>7일차</label><textarea name="day7" rows="2">${form.day7}</textarea></div>
    <div class="row"><label>8일차</label><textarea name="day8" rows="2">${form.day8}</textarea></div>
    <div class="row"><label>9일차</label><textarea name="day9" rows="2">${form.day9}</textarea></div>

    <div style="text-align:right">
      <button class="btn" type="submit">등록</button>
      <a class="btn" style="background:#6c757d;text-decoration:none" href="${pageContext.request.contextPath}/admin/package/list">목록</a>
    </div>
  </form>
</div>
</body>
</html>
