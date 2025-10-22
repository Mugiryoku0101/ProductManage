<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.entity.CategoryBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>カテゴリリスト</title>
<style>
body {
	font-family: Arial, sans-serif;
	max-width: 800px;
	margin: 50px auto;
	padding: 20px;
}

h1 {
	color: #333;
	border-bottom: 2px solid #4CAF50;
	padding-bottom: 10px;
}

.header {
	display: flex;
	justify-content: space-between;
	align-items: center;
	margin-bottom: 20px;
}

.btn-add {
	background-color: #45a049;
	color: white;
	padding: 10px 20px;
	text-decoretion: none;
	cursor: pointer;
	font-size: 14px;
}

.btn-add:hover {
	background-color: #45a049;
}

table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 20px;
	box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

th, td {padding 12px;
	text-align: left;
	border-bottom: 1px solid #ddd;
}

th {
background-color: #4CAF50;
	color: white;
	font-weight: bold;
}

tr:hover {
	background-color: #f5f5f5;
}

.no-data {
	text-align: center;
	padding: 20px;
	color: #666;
}
</style>
</head>
<body>
	<div class="header">
		<h1>カテゴリリスト</h1>
		<a href="/category/add" class="btn-add">+ 新規追加</a>
	</div>

	<table>
		<thead>
			<tr>
				<th>カテゴリID</th>
				<th>カテゴリ名</th>
			</tr>
		</thead>
		<tbody>
			<%
			List<CategoryBean> categoryList = (List<CategoryBean>) request.getAttribute("categoryList");
			if (categoryList != null && !categoryList.isEmpty()) {
				for (CategoryBean category : categoryList) {
			%>
			<tr>
				<td><%=category.getCategoryId()%></td>
				<td><%=category.getCategoryName()%></td>
			</tr>
			<%
			}
			} else {
			%>
			<tr>
				<td colspan="2" class="no-data">カテゴリが登録されていません</td>
			</tr>
			<% } %>
		</tbody>
	</table>
</body>
</html>



