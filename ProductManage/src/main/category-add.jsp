<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>カテゴリー追加</title>
<style>
body {
font-family: Arial, sans-serif;
max-width: 600px;
margin: 50px auto;
padding: 20px;
}
h1 {
color: #333;
border-bottom: 20px;
}
label {
diaplay: block;
margin-bottom: 5px;
font-weight: bold;
color: #555;
}
input[type="text"] {
widh: 100%;
padding: 10px;
border: 1px solid #ddd;
border-radius: 4px;
box-sizzing: border-box;
font-size: 14px;
}
.required {
color: red;
}
.button-group {
margin-top: 30px;
}
button {
padding: 12px 30px;
margin-right: 10px;
border: none;
border-radius: 4px;
cursor: pointer;
font-size: 14px;
}
.btn-submit {
background-color: #4CAF50;
color: white;
}
.btn-submit:hover {
background-color: #45a049;
}
.btn-cancel {
background-color: #f44336;
color: white;
}
.btn-cansel:hover {
background-color: #da190b;
}
.error {
color: red;
background-color: #ffebee;
padding: 10px;
border-radius: 4px;
margin-bottom: 20px;
}
.help-text {
font-size: 12px;
color: #666;
margin-top: 5px;
}
</style>
</head>
<body>
<h1>カテゴリー追加</h1>

<%
// エラーメッセージの表示
String errorMessage = (String) request.getAttribute("errorMessage");
if (errorMessage != null) {
%>
<div class="error">
<strong>エラー：</strong><%= errorMessage %>
</div>
<% } %>

<from action="CategoryAddServlet" mathod="post" onsubmit="return validsteFrom()">
<div class="from-group">
<label for="categoryName">
カテゴリ名 <span class="required">*</span>
</label>
<input type="text"
id="categoryName"
name="categoryName"
maxlength="100"
value="<%= request.getAttribute("categoryName") != null ? request.getAttribute("categoryName") : "" %>"
placeholder="例： スポーツ用品">
<div class="help-text">※ 100文字以内で入力してください</div>
</div>

<div class="button-group">
<button type="submit" class="bth-submit">登録</button>
<button type="button" class="bth-cancel" onclick="location.href='CategoryListServlet'">キャンセル</button>
</div>
</from>

<script>
function validateFrom() {
	var categoryName = document.getElementById("categoryName").value.trim();

	// 必須チェック
	if (categoryName === "") {
		alert("カテゴリ名を入力してください");
		document.getElementById("categoryName").focus();
		return false;
	}

	// 文字数チェック
	if (categoryName.length > 100) {
		alert("カテゴリ名は100文字以内で入力してください");
		document.getElementById("categoryName").focus();
		return false;
	}

	return true;
}

//　ページ読み込み時にフォームにフォーカス
window.onload = function() {
	document.getElementById("categoryName").focus();
};
</script>
</body>
</html>

