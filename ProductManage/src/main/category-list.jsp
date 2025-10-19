<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.entity.CategoryBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>カテゴリリスト</title>
<style>
body {
font-family: Arial, sans-serif;
margin: 20px;
}
h1 {
font-size: 24px;
margin-bottom: 20px;
}
table {
border-collapse: collapse;
width: 400px;
}
th, td {
border: 1px solid #000;
padding: 8px;
text-align: left;
}
th {
background-color: #f0f0f0;
font-weight: bold;
}
.error {
color: red;
margin-bottom: 20px;
}
</style>
</head>
<body>
<h1>カテゴリリスト</h1>

<%-- エラーメッセージの表示 --%>
<% String errorMessage = (String) request.getAttribute("errorMessage"); %>
<% if (errorMessage != null) { %>
<div class="error"><%= errorMessage %></div>
<% } %>

<%-- カテゴリリスト表示 --%>
<% List<CategoryBean> categoryList = (List<CategoryBean>) request.getAttribute("categoryList"); %>

<% if (categoryList != null && !categoryList.isEmpty()) { %>
<table>
<thead>
<tr>
<th>カテゴリID</th>
<th>カテゴリ名</th>
</tr>
</thead>
<tbody>
<% for (CategoryBean category : categoryList) { %>
<tr>
<td><%= category.getCategoryId() %></td>
<td><%= category.getCategoryName() %></td>
</tr>
<% } %>
</tbody>
</table>
<% } else if (errorMessage == null) { %>
<p>カテゴリ情報がありません。</p>
<% } %>

</body>
</html>