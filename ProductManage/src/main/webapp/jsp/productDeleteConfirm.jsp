<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="model.Product"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>商品削除確認 - 商品管理システム</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
<!-- 削除確認画面用のシンプルなスタイル -->
<style>
.warning-box {
	background-color: #fff3cd;
	border: 2px solid #ffc107;
	border-radius: 5px;
	padding: 20px;
	margin: 20px 0;
	color: #856404;
}

.warning-box h2 {
	color: #dc3545;
	margin-top: 0;
	font-size: 1.5em;
}

.product-info {
	background-color: #f8f9fa;
	border: 1px solid #dee2e6;
	border-radius: 5px;
	padding: 20px;
	margin: 20px 0;
}

.product-info table {
	width: 100%;
	border-collapse: collapse;
}

.product-info th {
	text-align: left;
	padding: 10px;
	width: 30%;
	background-color: #e9ecef;
	border-bottom: 1px solid #dee2e6;
}

.product-info td {
	padding: 10px;
	border-bottom: 1px solid #dee2e6;
}

.button-group {
	display: flex;
	gap: 15px;
	justify-content: center;
	margin-top: 30px;
}

.btn-danger {
	background-color: #dc3545;
	color: white;
	border: none;
	padding: 12px 30px;
	font-size: 16px;
	border-radius: 5px;
	cursor: pointer;
	text-decoration: none;
	display: inline-block;
}

.btn-danger:hover {
	background-color: #c82333;
}

.btn-secondary {
	background-color: #6c757d;
	color: white;
	border: none;
	padding: 12px 30px;
	font-size: 16px;
	border-radius: 5px;
	cursor: pointer;
	text-decoration: none;
	display: inline-block;
}

.btn-secondary:hover {
	background-color: #5a6268;
}
</style>
</head>
<body>
	<div class="container">
		<header>
			<h1>商品管理システム</h1>
			<p>商品削除確認</p>
		</header>

		<%
		Product product = (Product) request.getAttribute("product");

		if (product != null) {
		%>

		<!-- 警告メッセージ -->
		<div class="warning-box">

			<h2>削除確認</h2>

			<p>以下の商品を削除しようとしています。</p>
			<p>
				<strong>この操作は取り消すことができません。本当に削除してもよろしいですか？</strong>
			</p>
		</div>

		<!-- 削除対象の商品情報を表示 -->
		<div class="product-info">
			<h3>削除対象商品</h3>
			<table>
				<tr>
					<th>商品ID</th>
					<td><%=product.getProductId()%></td>
				</tr>
				<tr>
					<th>商品名</th>
					<td><%=product.getProductName()%></td>
				</tr>
				<tr>
					<th>価格</th>
					<td><%=String.format("%,d", product.getPrice())%></td>
				</tr>
				<tr>
					<th>在庫数</th>
					<td><%=product.getStock()%></td>
				</tr>
				<tr>
					<th>カテゴリ</th>
					<td><%=product.getCategoryName()%></td>
				</tr>
			</table>
		</div>
		<!-- 削除実行フォーム -->
		<form action="${pageContext.request.contextPath}/productDelete"
			method="post">
			<!-- 商品IDを隠しフィールドで送信 -->
			<input type="hidden" name="productId"
				value="<%=product.getProductId()%>">

			<!-- ボタングループ -->
			<div class="button-group">
				<!-- 削除実行ボタン -->
				<button type="submit" class="btn-danger"
					onclick="return confirm('本当に削除してもよろしいですか？');">はい、削除します</button>

				<!-- キャンセルボタン（商品一覧に戻る） -->
				<a href="${pageContext.request.contextPath}/products"
					class="btn-secondary">キャンセル</a>
			</div>
		</form>

		<%
		} else {
		%>
		<!-- 商品情報が取得できなかった場合 -->
		<div class="message error-message">
			<p>商品情報を取得できませんでした。</p>
		</div>
		<div class="button-group">
			<a href="${pageContext.request.contextPath}/products"
				class="btn-secondary">商品一覧に戻る</a>
		</div>
		<%
		}
		%>

		<footer>
			<p>&copy; 2025 商品管理システム</p>
		</footer>
	</div>
</body>
</html>

