document.addEventListener('DOMContentLoaded', function() {
    const calendarElement = document.getElementById("calendar-container");
    if (calendarElement) { // calendar-container가 있을 때만 실행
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
                location.href = `/GlobalOn/search.do?startDate=${startDate}&endDate=${endDate}`;
            } else {
                alert("출발일과 도착일을 모두 선택해주세요.");
            }
        });
    }
});