<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>GLOBAL ON</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/flatpickr/dist/flatpickr.min.css">
    <style>
        /* 기본 스타일 */
        body { margin: 0; background-color: #f0f2f5; font-family: 'Segoe UI', sans-serif; }
        
        /* 헤더 */
        .header { background-color: #007bff; color: white; padding: 20px 40px; display: flex; justify-content: space-between; align-items: center; }
        .header h1 { margin: 0; font-size: 1.8rem; font-weight: bold; cursor: pointer; }
        .nav-links a { color: white; text-decoration: none; margin-left: 20px; font-weight: bold; }
        .user-info { display: inline-block; margin-right: 15px; }
        
        /* 검색 기능 관련 스타일 */
        .search-wrapper { position: relative; flex-grow: 1; display: flex; justify-content: center; }
        .search-trigger {
            padding: 10px 20px;
            border-radius: 20px;
            background-color: rgba(255, 255, 255, 0.2);
            cursor: pointer;
            font-weight: bold;
            transition: background-color 0.3s; /* opacity 전환 추가 */
        }
        
        

        .search-container {
            position: absolute;
            top: 120%;
            background-color: white;
            border-radius: 8px;
            box-shadow: 0 8px 16px rgba(0,0,0,0.2);
            z-index: 1000;
            width: 600px; /* 이 값은 필요에 따라 유지하거나 max-width와 동일하게 조정하세요 */
            padding: 15px;
            left: 50%; /* 가운데 정렬을 위한 설정 */
            transform: translateX(-50%); /* 가운데 정렬을 위한 설정 */
            min-width: 900px; /* 드롭다운 자체의 최소 너비 설정, max-width와 비슷하게 */
            max-width: 2000px; /* max-width 2000px로 변경하셨다면 이 값과 일치시키세요 */
        }

        
        .search-bar form { display: flex; }
        .search-bar input[type="text"] {
            width: 100%;
            padding: 12px 20px;
            border: 1px solid #ccc;
            border-radius: 25px 0 0 25px;
            outline: none;
            font-size: 1rem;
        }
        .search-bar button { padding: 0 25px; border: 1px solid #ccc; border-left: none; background-color: #ffc107; cursor: pointer; border-radius: 0 25px 25px 0; font-size: 1.2rem;}
        .search-dropdown { display: flex; flex-wrap: wrap; gap: 20px; padding-top: 15px; }
        .country-column { flex-basis: 160px; }
        .country-column h4 { margin: 0 0 10px 0; border-bottom: 2px solid #007bff; padding-bottom: 10px; color: #333; }
        .country-column ul { list-style: none; padding: 0; margin: 0; }
        .country-column ul li a { display: block; padding: 8px 0; text-decoration: none; color: #555; }

        /* 메인 컨텐츠 스타일 */
        .main-container { width: 80%; max-width: 1200px; margin: 40px auto; display: flex; justify-content: center; align-items: flex-start; gap: 40px; }
        .main-left, .main-right { display: flex; flex-direction: column; background: #ffffff; border-radius: 8px; padding: 25px; box-shadow: 0 2px 8px rgba(0,0,0,0.08); }
        .main-left { flex: 2; }
        .main-right { flex: 1; }
        #calendar-container { width: 100%; border: none; }
        
        #searchBtn { width: 100%; padding: 10px; margin-top: 15px; background-color: #28a745; border: none; border-radius: 4px; color: white; cursor: pointer; }
    </style>
</head>
<body>
    <div class="header">
        <h1 onclick="location.href='${pageContext.request.contextPath}/main.do'">GLOBAL ON</h1>
        <div class="search-wrapper">
            <div class="search-trigger">상세검색 🔎</div>
            <div class="search-container">
                <div class="search-bar">
                    <form action="${pageContext.request.contextPath}/searchKeyword.do" method="get">
                        <input type="text" name="keyword" placeholder="여행지, 도시, 상품명 검색">
                        <button type="submit">🔍</button>
                    </form>
                </div>
                <div class="search-dropdown">
                    <c:forEach var="entry" items="${countryCityMap}">
                        <div class="country-column">
                            <h4>${entry.key}</h4>
                            <ul>
                                <c:forEach var="city" items="${entry.value}">
                                    <li><a href="${pageContext.request.contextPath}/citySearch.do?city=${city}">${city}</a></li>
                                </c:forEach>
                            </ul>
                        </div>
                    </c:forEach>
                </div>
            </div>
        </div>
        <div class="nav-links">
            <c:choose>
                <c:when test="${not empty sessionScope.loggedInUser}">
                    <span class="user-info">${sessionScope.loggedInUser.userName}님</span>
                    <a href="${pageContext.request.contextPath}/mypage.do">마이페이지</a>
                    <a href="${pageContext.request.contextPath}/logout.do">로그아웃</a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/loginForm.jsp">로그인</a>
                    <a href="${pageContext.request.contextPath}/registerForm.jsp">회원가입</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
    <div class="main-container">
        <div class="main-left">
            <h2>🔥 인기 여행 패키지</h2>
            <p>이곳에 인기 패키지 상품 목록이나 프로모션 배너 등을 표시할 수 있습니다.</p>
        </div>
        <div class="main-right">
            <h3>📅 날짜로 여행 찾기</h3>
            <div id="calendar-container"></div>
            <button type="button" id="searchBtn">선택한 날짜로 검색</button>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/flatpickr"></script>
    <script src="https://npmcdn.com/flatpickr/dist/l10n/ko.js"></script>

    <script>
        const contextPath = "${pageContext.request.contextPath}";
    </script>
    <%-- 
        기존에 있던 <script> 블록은 다음 단계에서 main.js 파일로 옮겨갈 것이므로,
        지금은 아래와 같이 main.js 파일을 연결하는 코드로 대체합니다. 
    --%>
    <script src="${pageContext.request.contextPath}/js/main.js"></script> 
</body>
</html>