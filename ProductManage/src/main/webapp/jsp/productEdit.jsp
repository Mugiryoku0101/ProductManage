<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.Product"%>
<%@ page import="model.Category"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>商品編集 - 商品管理システム</title>
<link rel="stylesheet"
	href=${pageContext.request.contextPath}/css/style.css">
<style>
.form-container {
	background-color: #ffffff;
	border: 1px solid #dee2e6;
	border-radius: 5px;
	padding: 30px;
	margin: 20px 0;
}

.form-group {
	margin-bottom: 20px;
}

.form-group label {
	display: block;
	font-weight: bold;
	margin-bottom: 8px;
	color: #333;
}

.required {
	color: #dc3545;
	font-weight: bold;
}

.form-group input[type="text"], .form-group input[type="number"],
	.form-group select {
	width: 100%;
	padding: 10px;
	border: 1px solid #ced4da;
	border-radius: 4px;
	font-size: 14px;
	box-sizing: border-box;
}

.form-group input:focus, .form-group select:focus {
	outline: none;
	border-color: #007bff;
	box-shadow: 0 0 0 0.2rem rgba(0, 123, 255, 0.25);
}

.button-group {
	display: flex;
	gap: 15px;
	justify-content: center;
	margin-top: 30px;
}

.btn {
	padding: 12px 30px;
	font-size: 16px;
	border-radius: 5px;
	cursor: pointer;
	text-decoration: none;
	display: inline-block;
	border: none;
}

.btn-primary {
	background-color: #007bff;
	color: white;
}

.btn-primary:hover {
	background-color: #0056b3;
}

.btn-secondary {
	background-color: #6c757d;
	color: white;
}

.btn-secondary:hover {
	background-color: #5a6268;
}

.error-message {
	background-color: #f8d7da;
	border: 1px solid #f5c6cb;
	color: #721c24;
	padding: 15px;
	border-radius: 5px;
	margin: 20px 0;
}

.error-list {
	margin: 10px 0;
	padding-left: 20px;
}

.error-list li {
	margin: 5px 0;
}

.product-id-display {
	background-color: #f8f9fa;
	padding: 10px;
	border-radius: 4px;
	color: #6c757d;
	font-weight: bold;
}
</style>
</head>
<body>
	<div class="container">
		<header>
			<h1>商品管理システム</h1>
			<p>商品編集</p>
		</header>

		<%
		List<String> errors = (List<String>) request.getAttribute("errors");
		if (errors != null && !errors.isEmpty()) {
		%>
		<div class="message error-message">
			<strong>入力エラーがあります：</strong>
			<ul class="error-List">
				<%
				for (String error : errors) {
				%>
				<li><%=error%></li>
				<%
}
%>
			</ul>
		</div>
		<%
}
%>

		<%
		Product product = (Product) request.getAttribute("product");
		if (product != null) {
		%>
		<div class="form-container">
			<form action="${pageContext.request.contextPath}/productEdit"
				method="post">

				<div class="form-group">
					<label>商品ID</label>
					<div class="product-id-display"><%=product.getProductId()%></div>
					<input type="hidden" name="id" value="<%=product.getProductId()%>">
				</div>

				<div class="form-group">
					<label for="name">商品名 <span class="required">*</span></label> <input
						type="text" id="name" name="name"
						value="<%=product.getProductName() != null ? product.getProductName() : ""%>"
						placeholder="商品名を入力してください" maxlength="100" required>
				</div>

				<div class="form-group">
					<label for="price">価格（円） <span class="required">*</span></label> <input
						type="number" id="price" name="price"
						value="<%=product.getPrice()%>" placeholder="0" min="0" required>
				</div>

				<div class="form-group">
					<label for="stock">在庫数 <span class="required">*</span></label> <input
						type="number" id="stock" name="stock"
						value="<%=product.getStock()%>" placeholder="0" min="0" required>
				</div>
				<div class="form-group">
					<label for="categoryId">カテゴリ <span class="required">*</span></label>
					<select id="categoryId" name="categoryId" required>
						<option value="">-- カテゴリを選択してください --</option>
						<%
						List<Category> categoryList = (List<Category>) request.getAttribute("categoryList");

						if (categoryList != null && !categoryList.isEmpty()) {
							for (Category category : categoryList) {
								boolean isSelected = (category.getCategoryId() == product.getCategoryId());
						%>
						<option value="<%=category.getCategoryId()%>"
							<%=isSelected ? "selected" : ""%>>
							<%=category.getCategoryName()%>
						</option>
						<%
						}
						}
						%>
					</select>
				</div>
				<div class="button-group">
					<button type="submit" class="btn btn-primary">更新</button>
					<a href="${pageContext.request.contextPath}/products"
						class="btn btn-secondary">キャンセル</a>
				</div>

			</form>
		</div>
		<%
		} else {
		%>
		<div class="message error-message">
			<p>商品情報を取得できませんでした。</p>
		</div>
		<div class="button-group">
			<a href="${pageContext.request.contextPath}/products"
				class="btn btn-secondary">商品一覧に戻る</a>
		</div>
		<%
		}
		%>

		<footer>
			<p>&copy; 2025 商品管理システム</p>
		</footer>
	</div>
</body>
</html>S