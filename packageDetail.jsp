<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>${packageDetail.pkg_name} - 상세 정보</title>
<style>
    body { font-family: 'Segoe UI', sans-serif; background-color: #f8f9fa; margin: 0; }
    .container { max-width: 900px; margin: 30px auto; background-color: #fff; border-radius: 8px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); overflow: hidden; }
    .main-image { width: 100%; height: 400px; object-fit: cover; }
    .content-wrapper { padding: 30px; }
    .title-section h1 { margin: 0 0 10px 0; color: #333; }
    .title-section p { margin: 0 0 20px 0; font-size: 1.2rem; color: #007bff; font-weight: bold; }
    
    .details-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 15px; margin-bottom: 30px; }
    .detail-item { background-color: #f8f9fa; padding: 15px; border-radius: 5px; }
    .detail-item strong { color: #555; }

    .itinerary-section h2 { border-bottom: 2px solid #007bff; padding-bottom: 10px; }
    .itinerary-scrollbox { max-height: 400px; overflow-y: auto; border: 1px solid #dee2e6; border-radius: 5px; padding: 0 20px; }
    .day-item { padding: 15px 0; border-bottom: 1px solid #eee; }
    .day-item:last-child { border-bottom: none; }
    .day-item h4 { margin: 0 0 5px 0; color: #0056b3; }
    .day-item p { margin: 0; }

    .booking-section { text-align: center; margin-top: 30px; }
    .booking-btn { padding: 15px 40px; background-color: #28a745; color: white; text-decoration: none; border-radius: 5px; font-size: 1.2rem; font-weight: bold; }
</style>
</head>
<body>
    <div class="container">
        <img src="${pageContext.request.contextPath}${packageDetail.image}" alt="${packageDetail.pkg_name}" class="main-image" onerror="this.src='https://via.placeholder.com/900x400.png?text=Image+Not+Found'">
        
        <div class="content-wrapper">
            <div class="title-section">
                <h1>${packageDetail.pkg_name}</h1>
                <p><fmt:formatNumber value="${packageDetail.price}" pattern="#,###" /> 원</p>
            </div>

            <div class="details-grid">
                <div class="detail-item"><strong>여행 국가:</strong> ${packageDetail.trip_country}</div>
                <div class="detail-item"><strong>주요 도시:</strong> ${packageDetail.trip_city}</div>
                <div class="detail-item"><strong>여행 기간:</strong> ${packageDetail.trip_days}</div>
                <div class="detail-item"><strong>출발일:</strong> <fmt:formatDate value="${packageDetail.start_date}" pattern="yyyy년 MM월 dd일"/></div>
            </div>

            <div class="itinerary-section">
                <h2>상세 일정 📜</h2>
                <div class="itinerary-scrollbox">
                    <c:if test="${not empty packageDetail.day1}"><div class="day-item"><h4>1일차</h4><p>${packageDetail.day1}</p></div></c:if>
                    <c:if test="${not empty packageDetail.day2}"><div class="day-item"><h4>2일차</h4><p>${packageDetail.day2}</p></div></c:if>
                    <c:if test="${not empty packageDetail.day3}"><div class="day-item"><h4>3일차</h4><p>${packageDetail.day3}</p></div></c:if>
                    <c:if test="${not empty packageDetail.day4}"><div class="day-item"><h4>4일차</h4><p>${packageDetail.day4}</p></div></c:if>
                    <c:if test="${not empty packageDetail.day5}"><div class="day-item"><h4>5일차</h4><p>${packageDetail.day5}</p></div></c:if>
                    <c:if test="${not empty packageDetail.day6}"><div class="day-item"><h4>6일차</h4><p>${packageDetail.day6}</p></div></c:if>
                    <c:if test="${not empty packageDetail.day7}"><div class="day-item"><h4>7일차</h4><p>${packageDetail.day7}</p></div></c:if>
                    <c:if test="${not empty packageDetail.day8}"><div class="day-item"><h4>8일차</h4><p>${packageDetail.day8}</p></div></c:if>
                    <c:if test="${not empty packageDetail.day9}"><div class="day-item"><h4>9일차</h4><p>${packageDetail.day9}</p></div></c:if>
                </div>
            </div>

            <div class="booking-section">
                <a href="#" class="booking-btn">예약하기</a>
            </div>
        </div>
    </div>
</body>
</html>