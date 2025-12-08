<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.Category"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>商品登録 - 商品管理システム</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="container">
		<header>
			<h1>商品管理システム</h1>
			<p>商品登録</p>
		</header>

		<!-- エラーメッセージの表示 -->
		<%
List<String> errors = (List<String>) request.getAttribute("errors");
if (errors != null && !errors.isEmpty()) {
%>
		<div class="message error-message">
			<ul class="error-List">
				<% for (String error : errors) { %>
				<li><%= error %></li>
				<% } %>
			</ul>
		</div>
		<% } %>

		<!-- 商品登録フォーム -->
		<div class="form-container">
			<form action="${pageContext.request.contextPath}/productAdd"
				method="post"> <!-- 商品名入力 -->
			<div class="form-group">
				<label for="productName">商品名 <span class="required">*</span></label>
				<input type="text" id="productName" name="productName"
				value="<%= request.getAttribute("productName") != null ? request.getAttribute("productName") : "" %>"
				placeholder="商品名を入力してください" maxlength="200" required>
			</div>

			<!-- 価格入力 -->
			<div class="form-group">
				<label for="price">価格（円） <span class="required">*</span></label> <input
					type="number" id="price" name="price"
					value="<%= request.getAttribute("price") != null ? request.getAttribute("price") : "" %>"
					placeholder="0" min="0" required>
			</div>

			<!-- 在庫数入力 -->
			<div class="form-group">
				<label for="stock">在庫数 <span class="required">*</span></label> <input
					type="number" id="stock" name="stock"
					value="<%= request.getAttribute("stock") != null ? request.getAttribute("stock") : "" %>"
					placeholder="0" min="0" required>
			</div>

			<!-- カテゴリ選択 -->
			<div class="form-group">
				<label for="categoryId">カテゴリ <span class="required">*</span></label>
				<select id="categoryId" name="categoryId" required>
					<option value="">-- カテゴリを選択してください --</option>
					<%
List<Category> categoryList = (List<Category>) request.getAttribute("categoryList");
String selectedCategoryId = (String) request.getAttribute("categoryId");
	
		if (categoryList != null && !categoryList.isEmpty()) {
			for (Category category : categoryList) {
				boolean isSelected = false;
				if (selectedCategoryId != null &&
					selectedCategoryId.equals(String.valueOf(category.getCategoryId()))) {
						isSelected = true;
					}
					%>
					<option value="<%= category.getCategoryId() %>"
						<%= isSelected ? "selected" : "" %>>
						<%= category.getCategoryName() %>
					</option>
					<%
					}
					}
					%>
				</select>
			</div>

			<!-- ボタングループ -->
			<div class="button-group">
				<button type="submit" class="btn btn-primary">登録</button>
				<a href="${pageContext.request.contextPath}/products"
					class="btn btn-secondary">キャンセル</a>
			</div>
			</form>
		</div>
		
		<footer>
			<p>&copy; 2025 商品管理システム</p>
		</footer>
	</div>
</body>
</html>