<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>エラー - ユーザー管理システム</title>
<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	font-family: 'Segoe UI', Tahoma, Geneva, Verdama, sans-serif;
	background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
	min-height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
	padding: 20px;
}

.error-container {
	background: white;
	padding: 40px;
	border-radius: 10px;
	box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
	text-align: center;
	max-width: 500px;
	width: 100%;
}

.error-icon {
	font-size: 80px;
	margin-bottom: 20px;
}

h1 {
	color: #c33;
	margin-bottom: 20px;
	font-size: 28px;
}

.error-message {
	color: #666;
	margin-bottom: 30px;
	font-size: 16px;
	line-height: 1.6;
}

.btn-login {
	display: inline-block;
	padding: 12px 30px;
	background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
	color: white;
	text-decoration: none;
	border-radius: 5px;
	font-size: 16px;
	font-weight: 600;
	transition: transform 0.2s;
}

.btn-login:hover {
	transform: translateY(-2px);
}

.error-details {
	margin-top: 30px;
	padding: 20px;
	background: #f8f9fa;
	border-radius: 5px;
	text-align: left;
}

.error-details h3 {
	color: #333;
	margin-bottom: 10px;
	font-size: 16px;
}

.error-details p {
	color: #666;
	font-size: 14px;
	line-height: 1.6;
}
</style>
</head>
<body>
	<div class="error-container">
		<div class="error-icon">✖</div>
		<h1>アクセスエラー</h1>

		<div class="error-message">
			<%
			String errorMessage = (String) request.getAttribute("errorMessage");
			if (errorMessage != null) {
				out.println(errorMessage);
			} else {
				out.println("このページにアクセスする権限がありません。");
			}
			%>
		</div>

		<a href="<%=request.getContextPath()%>/login" class="btn-login">
			ログイン画面へ </a>

		<div class="error-details">
			<h3>考えられる原因</h3>
			<p>
				・セッションが無効になっています<br> 
				・ログインせずにページにアクセスしました<br>
				・セッションがタイムアウトしました
			</p>
		</div>
	</div>
</body>
</html>