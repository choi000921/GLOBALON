<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>회원가입</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 20px; background-color: #f0f2f5; }
        .container { max-width: 450px; margin: 40px auto; padding: 30px; border-radius: 8px; background-color: #ffffff; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
        h2 { text-align: center; color: #333; margin-bottom: 30px; }
        form div { margin-bottom: 18px; }
        label { display: block; margin-bottom: 6px; font-weight: bold; color: #555; }
        input[type="text"], input[type="password"], input[type="email"], input[type="tel"], input[type="date"] {
            width: calc(100% - 22px);
            padding: 11px;
            border: 1px solid #ccc;
            border-radius: 4px;
            font-size: 1rem;
        }
        .gender-options label { display: inline-block; margin-right: 15px; font-weight: normal; }
        .gender-options input[type="radio"] { margin-right: 5px; vertical-align: middle; }
        input[type="submit"] {
            display: block; width: 100%; padding: 12px;
            background-color: #007bff; color: white; border: none; border-radius: 4px;
            font-size: 1.1rem; cursor: pointer; transition: background-color 0.3s ease; margin-top: 25px;
        }
        input[type="submit"]:hover { background-color: #0056b3; }
        .alert { padding: 10px; border-radius: 4px; margin-bottom: 15px; text-align: center; }
        .alert-error  { color: #d9534f; background-color: #f2dede; border: 1px solid #ebccd1; }
        .login-link { text-align: center; margin-top: 20px; }
        .login-link a { color: #007bff; text-decoration: none; }
        .login-link a:hover { text-decoration: underline; }
    </style>
    <script>
        function checkForm(e){
            var pw  = document.getElementById('user_pw').value;
            var cpw = document.getElementById('confirm_pw').value;
            if(pw !== cpw){
                e.preventDefault();
                alert('비밀번호와 비밀번호 확인이 일치하지 않습니다.');
                document.getElementById('confirm_pw').focus();
            }
        }
        window.addEventListener('DOMContentLoaded', function(){
            document.getElementById('registerForm').addEventListener('submit', checkForm);
        });
    </script>
</head>
<body>
    <div class="container">
        <h2>회원가입</h2>

        <c:if test="${not empty requestScope.error or not empty requestScope.errorMessage}">
            <div class="alert alert-error">
                <c:out value="${requestScope.error != null ? requestScope.error : requestScope.errorMessage}" />
            </div>
        </c:if>

        <form id="registerForm" action="${pageContext.request.contextPath}/register.do" method="post">
            <div>
                <label for="user_id">아이디</label>
                <input type="text" id="user_id" name="user_id" required value="${fn:escapeXml(param.user_id)}">
            </div>
            <div>
                <label for="user_pw">비밀번호</label>
                <input type="password" id="user_pw" name="user_pw" required>
            </div>
            <div>
                <label for="confirm_pw">비밀번호 확인</label>
                <input type="password" id="confirm_pw" name="confirm_pw" required>
            </div>
            <div>
                <label for="user_name">이름</label>
                <input type="text" id="user_name" name="user_name" required value="${fn:escapeXml(param.user_name)}">
            </div>
            <div>
                <label>성별</label>
                <div class="gender-options">
                    <label for="gender_male">
                        <input type="radio" id="gender_male" name="gender" value="Male"
                               <c:if test="${param.gender == 'Male'}">checked</c:if> required> 남자
                    </label>
                    <label for="gender_female">
                        <input type="radio" id="gender_female" name="gender" value="Female"
                               <c:if test="${param.gender == 'Female'}">checked</c:if>> 여자
                    </label>
                </div>
            </div>
            <div>
                <label for="email">이메일</label>
                <input type="email" id="email" name="email" required value="${fn:escapeXml(param.email)}">
            </div>
            <div>
                <label for="phone">휴대폰번호</label>
                <input type="tel" id="phone" name="phone" placeholder="010-1234-5678"
                       value="${fn:escapeXml(param.phone)}">
            </div>
            <div>
                <label for="birth_date">생년월일</label>
                <input type="date" id="birth_date" name="birth_date" value="${param.birth_date}">
            </div>
            <div>
                <input type="submit" value="가입하기">
            </div>
        </form>

        <div class="login-link">
            이미 회원이신가요?
            <a href="${pageContext.request.contextPath}/login.do">로그인</a>
        </div>
    </div>
</body>
</html>
