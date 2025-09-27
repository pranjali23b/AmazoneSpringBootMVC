<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Sign Up | Amazon ShopMate</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="resources/css/style.css">
</head>
<body>

<jsp:include page="header.jsp" />

<div class="form-container">
	<h2>Sign Up</h2>
	<form action="/register" method="post">
		<label for="cid">Customer ID</label>
		<input type="number" id="cid" name="cid" required>

		<label for="userName">User Name</label>
		<input type="text" id="userName" name="userName" required>

		<label for="pass">Password</label>
		<input type="password" id="pass" name="pass" required>

		<label for="email">Email</label>
		<input type="email" id="email" name="email" required>

		<label for="mob">Mobile Number</label>
		<input type="text" id="mob" name="mob" >

		<button type="submit">Register</button>
	</form>
</div>


<jsp:include page="footer.jsp" />

</body>
</html>
