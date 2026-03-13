// main.js 파일

document.addEventListener('DOMContentLoaded', function() {
    // --- 마우스 이벤트 핸들링 코드 ---
    const searchWrapper = document.querySelector('.search-wrapper');
    const searchContainer = document.querySelector('.search-container');

    if (searchWrapper && searchContainer) {
        searchWrapper.addEventListener('mouseenter', function() {
            searchContainer.style.display = 'block';
        });

        searchWrapper.addEventListener('mouseleave', function() {
            searchContainer.style.display = 'none';
        });
    }

    // --- 달력 기능 코드 ---
    const calendarElement = document.getElementById("calendar-container");
    if (calendarElement) { // 달력 요소가 페이지에 있을 때만 실행
        const fp = flatpickr(calendarElement, {
            inline: true,
            mode: "range",
            dateFormat: "Y-m-d",
            locale: "ko"
        });

        const dateSearchButton = document.getElementById("searchBtn");
        dateSearchButton.addEventListener("click", function() {
            const selectedDates = fp.selectedDates;
            if (selectedDates.length === 2) {
                const startDate = flatpickr.formatDate(selectedDates[0], "Y-m-d");
                const endDate = flatpickr.formatDate(selectedDates[1], "Y-m-d");

                // index.jsp에서 만들어준 contextPath 변수를 사용합니다.
                location.href = `${contextPath}/search.do?startDate=${startDate}&endDate=${endDate}`;
            } else {
                alert("출발일과 도착일을 모두 선택해주세요.");
            }
        });
    }
});