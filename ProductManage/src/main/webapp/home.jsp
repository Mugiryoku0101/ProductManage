<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="loginlogout.model.User"%>
<%
// セッションからユーザー情報を取得
User user = (User) request.getAttribute("user");
if (user == null) {
	response.sendRedirect(request.getContextPath() + "/login");
	return;
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>ホーム - ユーザー管理システム</title>
<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	font-family: 'Segoe UI', Tahoma, Geneva, Verdama, sans-serif;
	background: #f5f5f5;
}

.header {
	background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
	color: white;
	padding: 20px 0;
	box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

.header-content {
	max-width: 1200px;
	margin: 0 auto;
	padding: 0 20px;
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.header h1 {
	font-size: 24px;
}

.user-info {
	display: flex;
	align-items: center;
	gap: 20px;
}

.btn-logout {
	padding: 10px 20px;
	background: rgba(255, 255, 255, 0.2);
	color: white;
	border: 2px solid white;
	border-radius: 5px;
	cursor: pointer;
	font-size: 14px;
	font-weight: 600;
	transition: all 0.3s;
	text-decoration: none;
	display: inline-block;
}

.btn-logout:hover {
	background: white;
	color: #667eea;
}

.container {
	max-width: 1200px;
	margin: 40px auto;
	padding: 0 20px;
}

.welcome-card {
	background: white;
	padding: 40px;
	border-radius: 10px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
	text-align: center;
	margin-bottom: 30px;
}

.welcome-card h2 {
	color: #333;
	margin-bottom: 10px;
	font-size: 28px;
}

.welcome-card p {
	color: #666;
	font-size: 16px;
}

.info-grid {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
	gap: 20px;
	margin-top: 30px;
}

.info-card {
	background: white;
	padding: 30px;
	border-radius: 10px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.info-card h3 {
	color: #667eea;
	margin-bottom: 15px;
	font-size: 20px;
}

.info-item {
	display: flex;
	justify-content: space-between;
	padding: 10px 0;
	border-bottom: 1px solid #eee;
}

.info-item:last-child {
	border-bottom: none;
}

.info-label {
	color: #666;
	font-weight: 500;
}

.info-value {
	color: #333;
	font-weight: 600;
}

.session-status {
	display: inline-block;
	padding: 5px 15px;
	background: #4caf50;
	color: white;
	border-radius: 20px;
	font-size: 14px;
}
</style>
</head>
<body>
	<!-- ヘッダー -->
	<div class="header">
		<div class="header-content">
			<h1>ユーザー管理システム</h1>
			<div class="user-info">
				<span>👤 <%=user.getUserName()%> さん
				</span>
				<form action="<%=request.getContextPath()%>/logout" method="post"
					style="margin: 0;">
					<button type="submit" class="btn-logout">ログアウト</button>
				</form>
			</div>
		</div>
	</div>

	<!-- メインコンテンツ -->
	<div class="container">
		<!-- ウェルカムカード -->
		<div class="welcome-card">
			<h2>
				ようこそ、<%=user.getUserName()%>
				さん！
			</h2>
			<p>ログインが完了しました。セッションが有効になっています。</p>
			<p style="margin-top: 10px;">
				<span class="session-status">✓ セッション有効</span>
			</p>
		</div>

		<!-- 情報グリッド -->
		<div class="info-grid">
			<!-- ユーザー情報 -->
			<div class="info-card">
				<h3>👤 ユーザー情報</h3>
				<div class="info-items">
					<span class="info-label">ユーザーID：</span> <span class="info-value"><%=user.getUserId()%></span>
				</div>
				<div class="info-items">
					<span class="info-label">ユーザー名：</span> <span class="info-value"><%=user.getUserName()%></span>
				</div>
				<div class="info-items">
					<span class="info-label">ログイン状態</span> <span class="info-value"
						style="color: #4caf50;">ログイン中</span>
				</div>
			</div>

			<!-- セッション情報 -->
			<div class="info-card">
				<h3>セッション情報</h3>
				<div class="info-items">
					<span class="info-label">セッションID：</span> <span class="info-value"
						style="font-size: 12px; word-break: break-all;"> <%=session.getId()%>
					</span>
				</div>
				<div class="info-item">
					<span class="info-label">セッション作成時刻</span> <span class="info-value">
						<%=new java.text.SimpleDateFormat("yyyy/MM/dd HH:mm:ss")
		.format(new java.util.Date(session.getCreationTime()))%>
					</span>
				</div>
				<div class="info-items">
					<span class="info-label">最終アクセス時間</span> <span class="info-value">
						<%=new java.text.SimpleDateFormat("yyyy/MM/dd HH:mm:ss")
		.format(new java.util.Date(session.getLastAccessedTime()))%>
					</span>
				</div>
			</div>

			<!-- 操作メニュー -->
			<div class="info-card">
				<h3>操作メニュー</h3>
				<div style="text-align: center; padding: 20px 0;">
					<p style="color: #666; margin-bottom: 20px;">
						ログアウトするには、 <br> 右上のログアウトボタンを押してください。
					</p>
					<form action="<%=request.getContextPath()%>/logout" method="post">
						<button type="submit"
							style="padding: 12px 30px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; border: none; border-radius: 5px; font-size: 16px; cursor: pointer; font-weight: 600;">
							ログアウト</button>
					</form>
				</div>
			</div>
		</div>
	</div>
</body>
</html>