<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %> <%-- 날짜와 숫자 포맷팅을 위한 태그 라이브러리 --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>여행 패키지 검색 결과</title>
<style>
    body { 
        font-family: 'Segoe UI', sans-serif; 
        margin: 0;
        background-color: #f8f9fa;
    }
    .container {
        max-width: 900px;
        margin: 30px auto;
        padding: 20px;
    }
    h1 {
        color: #333;
        border-bottom: 3px solid #007bff;
        padding-bottom: 10px;
    }
    .package-item {
        display: flex; /* 이미지와 설명을 나란히 배치 */
        border: 1px solid #dee2e6;
        border-radius: 8px;
        padding: 20px;
        margin-bottom: 20px;
        background-color: #ffffff;
        box-shadow: 0 2px 5px rgba(0,0,0,0.05);
        transition: box-shadow 0.3s ease;
    }
    .package-item:hover {
        box-shadow: 0 4px 15px rgba(0,0,0,0.1);
    }
    .package-image {
        width: 200px;
        height: 150px;
        object-fit: cover; /* 이미지가 비율에 맞게 채워지도록 */
        border-radius: 8px;
        margin-right: 20px;
    }
    .package-details {
        flex: 1; /* 남은 공간을 모두 차지 */
    }
    .package-details h3 {
        margin-top: 0;
        color: #0056b3;
    }
    .no-result {
        text-align: center;
        color: #6c757d;
        padding: 80px 20px;
        border: 2px dashed #dee2e6;
        border-radius: 8px;
        background-color: #ffffff;
    }
    .home-link {
        display: inline-block;
        margin-top: 20px;
        padding: 10px 20px;
        background-color: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }
    .package-link {
        text-decoration: none;
        color: inherit;
    }
</style>
</head>
<body>

    <div class="container">
        <h1>✈️ 여행 패키지 검색 결과</h1>
        
        <%-- JSTL의 choose, when, otherwise를 사용하여 검색 결과 유무를 확인 --%>
        <c:choose>
            <%-- 서블릿이 보내준 tripList가 비어있을 경우 --%>
            <c:when test="${empty tripList}">
                <div class="no-result">
                    <h2>해당 날짜에 출발하는 패키지가 없습니다.</h2>
                    <p>다른 날짜를 선택하여 다시 검색해보세요.</p>
                </div>
            </c:when>

            <%-- 검색 결과가 있을 경우 --%>
            <c:otherwise>
                <%-- tripList에 담긴 데이터를 'trip'이라는 이름으로 하나씩 꺼내서 반복 --%>
                <%-- tripList에 담긴 데이터를 'trip'이라는 이름으로 하나씩 꺼내서 반복 --%>
    <c:forEach var="trip" items="${tripList}">
        <%-- 각 항목을 a 태그로 감싸서 클릭 가능한 링크로 만듭니다 --%>
        <a href="${pageContext.request.contextPath}/packageDetail.do?trip_id=${trip.trip_id}" class="package-link">
            <div class="package-item">
                <img src="${pageContext.request.contextPath}${trip.image}" alt="${trip.pkg_name}" class="package-image" onerror="this.src='https://via.placeholder.com/200x150.png?text=No+Image'">
                
                <div class="package-details">
                    <h3>${trip.pkg_name}</h3>
                    <p>
                        <strong>여행지:</strong> ${trip.trip_country} (${trip.trip_city}) <br>
                        <strong>여행기간:</strong> 
                        <fmt:formatDate value="${trip.start_date}" pattern="yyyy년 MM월 dd일"/> ~ 
                        <fmt:formatDate value="${trip.end_date}" pattern="yyyy년 MM월 dd일"/> 
                        (${trip.trip_days}) <br>
                        <strong>가격:</strong> <fmt:formatNumber value="${trip.price}" pattern="#,###" />원 <br>
                        <strong>최대인원:</strong> ${trip.max_people}명
                    </p>
                </div>
            </div>
        </a>
    </c:forEach>
            </c:otherwise>
        </c:choose>
        
        <a href="index.jsp" class="home-link">메인으로 돌아가기</a>
    </div>

</body>
</html>