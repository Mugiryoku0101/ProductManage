<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.Product"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>商品一覧 - 商品管理システム</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
<style>
.btn-delete {
	background-color: #dc3545;
	color: white;
	border: none;
	padding: 5px 15px;
	font-size: 14px;
	border-radius: 3px;
	cursor: pointer;
	text-decoration: none;
	display: inline-block;
}

.btn-delete:hover {
	background-color: #c82333;
}

.error-message {
	background-color: #f8d7da;
	border: 1px solid #f5c6cb;
	color: #721c24;
	padding: 15px;
	border-radius: 5px;
	margin: 20px 0;
}
</style>
</head>
<body>
	<div class="container">
		<header>
			<h1>商品管理システム</h1>
			<p>商品一覧</p>
		</header>
		<%
		String errorParam = request.getParameter("error");
		if (errorParam != null) {
			String errorMessage = "";
			switch (errorParam) {
			case "invalid_id":
				errorMessage = "無効な商品IDが指定されました。";
				break;
			case "not_found":
				errorMessage = "指定された商品が見つかりませんでした。";
				break;
			case "delete_failed":
				errorMessage = "商品の削除に失敗しました。";
				break;
			case "db_error":
				errorMessage = "データベースエラーが発生しました。";
				break;
			case "driver_not_found":
				errorMessage = "データベースドライバーが見つかりません。";
				break;
			default:
				errorMessage = "エラーが発生しました。";
			}
		%>
		<div class="message error-message">
			<%=errorMessage%>
		</div>
		<%
}
%>

		<!-- 更新成功メッセージの表示 -->
		<%
		String updateSuccess = request.getParameter("updateSuccess");
		if (updateSuccess != null) {
		%>
		<div class="message success-message">商品情報を正常に更新しました。</div>
		<%
}
%>

		<!-- 削除成功メッセージの表示 -->
		<%
		String deleteSuccess = request.getParameter("deleteSuccess");
		if (deleteSuccess != null) {
		%>
		<div class="message success-message">商品を正常に削除しました。</div>
		<%
}
%>

		<!-- 成功メッセージの表示 -->
		<%
		String successMessage = (String) request.getAttribute("successMessage");
		%>
		<%
		if (successMessage != null) {
		%>
		<div class="message success-message">
			<%=successMessage%>
		</div>
		<%
		}
		%>

		<!-- 商品登録ボタン -->
		<div class="button-container">
			<a href="${pageContext.request.contextPath}/productRegister"
				class="btn btn-primary"> 新商品登録 </a>
		</div>

		<!-- 商品一覧テーブル -->
		<div class="table-container">
			<%
			List<Product> productList = (List<Product>) request.getAttribute("productList");

			if (productList != null && !productList.isEmpty()) {
			%>
			<table>
				<thead>
					<tr>
						<th>商品ID</th>
						<th>商品名</th>
						<th>価格</th>
						<th>在庫数</th>
						<th>カテゴリ</th>
						<th>操作</th>
					</tr>
				</thead>
				<tbody>
					<%
					for (Product product : productList) {
					%>
					<tr>
						<td><%=product.getProductId()%></td>
						<td><%=product.getProductName()%></td>
						<td><%=String.format("%,d", product.getPrice())%></td>
						<td><%=product.getStock()%></td>
						<td><%=product.getCategoryName()%></td>
						<td><a
							href="${pageContext.request.contextPath}/productEdit?id=<%=product.getProductId()%>"
							class="btn-edit">編集</a> <a
							href="${pageContext.request.contextPath}/productDelete?id=<%=product.getProductId()%>"
							class="btn-delete"> 削除 </a></td>
					</tr>
					<%
					}
					%>
				</tbody>
			</table>
			<%
} else {
%>
			<p class="no-data">登録されている商品がありません。</p>
			<%
}
%>
		</div>

		<footer>
			<p>&copy; 2025 商品管理システム</p>
		</footer>
	</div>
</body>
</html>