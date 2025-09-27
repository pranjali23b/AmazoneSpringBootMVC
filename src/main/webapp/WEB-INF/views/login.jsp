<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Amazon | Login</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="resources/css/style.css">
</head>
<body>

	<jsp:include page="header.jsp" />

	<div class="form-container">
		
		<div class="msg">${msg}</div>

		<h2>Login to Amazon ShopMate</h2>
		<form action="/verify-login" method="post">
			<input type="text" name="userName" placeholder="Username" required
				autofocus /> <input type="password" name="pass"
				placeholder="Password" required /> <input type="submit"
				value="Login" />
		</form>

		<div class="links">
			<a href="/get-signupPage">Sign Up</a> | <a href="/">Home</a>
		</div>
	</div>

	<jsp:include page="footer.jsp" />

</body>
</html>
