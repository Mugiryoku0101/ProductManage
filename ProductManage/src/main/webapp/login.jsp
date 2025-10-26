
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>ログイン - ユーザー管理システム</title>
<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
	background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
	min-height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
	padding: 20px;
}

.login-container {
	background: white;
	padding: 40px;
	border-radius: 10px;
	box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
	width: 100%;
	max-width: 400px;
}

h1 {
	color: #333;
	text-align: center;
	margin-bottom: 30px;
	font-size: 28px;
}

.form-group {
	margin-bottom: 20px;
}

label {
	display: block;
	margin-bottom: 8px;
	color: #555;
	font-weight: 500;
}

input[type="text"], input[type="password"] {
	width: 100%;
	padding: 12px;
	border: 2px solid #ddd;
	border-radius: 5px;
	font-size: 14px;
	transition: border-color 0.3s;
}

input[type="text"]:focus, input[type="password"]:focus {
	outline: none;
	border-color: #667eea;
}

.btn-login {
	width: 100%;
	padding: 12px;
	background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
	color: white;
	border: none;
	border-radius: 5px;
	font-size: 16px;
	font-weight: 600;
	cursor: pointer;
	transition: transform 0.2s;
}

.btn-login:hover {
	transform: translateY(-2px);
}

.message {
	padding: 12px;
	border-radius: 5px;
	margin-bottom: 20px;
	text-align: center;
}

.error-message {
	background-color: #fee;
	color: #c33;
	border: 1px solid #fcc;
}

.success-message {
	background-color: #efe;
	color: #3c3;
	border: 1px solid #cfc;
}

.test-info {
	margin-top: 20px;
	padding: 15px;
	background-color: #f8f9fa;
	border-radius: 5px;
	font-size: 13px;
	color: #666;
}

.test-info h3 {
	margin-bottom: 10px;
	color: #333;
	font-size: 14px;
}

.test-info p {
	margin: 5px 0;
}
</style>
</head>
<body>
	<div class="login-container">
		<h1>ログイン</h1>

		<!-- エラーメッセージの表示 -->
		<% if (request.getAttribute("errorMessage") != null) { %>
		<div class="message error-message">
			<%= request.getAttribute("errorMessage") %>
		</div>
		<% } %>

		<!-- 成功メッセージの表示 -->
		<% if (request.getAttribute("message") != null) { %>
		<div class="message success-message">
			<%= request.getAttribute("message") %>
		</div>
		<% } %>

		<!-- ログインフォーム -->
		<form action="<%= request.getContextPath() %>/login" method="post">
			<div class="form-group">
				<label for="userId">ユーザーID</label> <input type="text" id="userId"
					name="userId" placeholder="ユーザーIDを入力" required autofocus>
			</div>

			<div class="form-group">
				<label for="password">パスワード</label> <input type="password"
					id="password" name="password" placeholder="パスワードを入力" required>
			</div>

			<button type="submit" class="btn-login">ログイン</button>
		</form>

		<!-- テスト用アカウント情報 -->
		<div class="test-info">
			<h3>テスト用アカウント</h3>
			<p>
				<strong>管理者：</strong> admin / password
			</p>
			<p>
				<strong>ユーザー1：</strong> user1 / pass123
			</p>
			<p>
				<strong>テストユーザー：</strong> test / test
			</p>
		</div>
	</div>
</body>
</html>