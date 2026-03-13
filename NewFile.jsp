<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>달력 기능 테스트</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/flatpickr/dist/flatpickr.min.css">
    <style>
        /* 페이지 중앙 정렬을 위한 간단한 스타일 */
        body {
            font-family: 'Segoe UI', sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
            background-color: #f0f2f5;
        }
        .calendar-wrapper {
            width: 350px; /* 달력 컨테이너 너비 지정 */
            padding: 25px;
            border-radius: 8px;
            background-color: #ffffff;
            box-shadow: 0 4px M;
        }
        h2 {
            text-align: center;
            margin-top: 0;
            margin-bottom: 20px;
            color: #333;
        }
        #searchBtn {
            width: 100%;
            padding: 12px;
            margin-top: 15px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 1rem;
            cursor: pointer;
        }
    </style>
</head>
<body>

    <div class="calendar-wrapper">
        <h2>📅 날짜로 여행 찾기</h2>
        
        <div id="calendar-container"></div>
        
        <button type="button" id="searchBtn">선택한 날짜로 검색</button>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/flatpickr"></script>
    <script src="https://npmcdn.com/flatpickr/dist/l10n/ko.js"></script>
    
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            // 달력 생성 및 설정
            const calendarElement = document.getElementById("calendar-container");
            const fp = flatpickr(calendarElement, {
                inline: true,       // 항상 달력이 보이도록 설정
                mode: "range",      // 날짜 범위를 선택하는 모드
                dateFormat: "Y-m-d",// 날짜 형식
                locale: "ko"        // 한국어
            });

            // 검색 버튼에 클릭 이벤트를 연결합니다.
            const searchButton = document.getElementById("searchBtn");
            searchButton.addEventListener("click", function() {
                const selectedDates = fp.selectedDates;
                if (selectedDates.length === 2) {
                    const startDate = flatpickr.formatDate(selectedDates[0], "Y-m-d");
                    const endDate = flatpickr.formatDate(selectedDates[1], "Y-m-d");
                    
                    // 여기서는 서블릿으로 보내는 대신, alert 창으로 선택된 날짜를 보여줍니다.
                    alert("시작일: " + startDate + "\n종료일: " + endDate);
                    
                } else {
                    alert("출발일과 도착일을 모두 선택해주세요.");
                }
            });
        });
    </script>

</body>
</html>