<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AMZ | Customers Details</title>
<link rel="stylesheet" href="resources/css/style.css">

</head>

<body>
	<%-- Header include --%>
	<jsp:include page="header.jsp" />
<div class="list-container">

	<h2>Customer List</h2>
	<table border="1" cellpadding="5" cellspacing="0">
		<tr>
			<th>Customer ID</th>
			<th>User Name</th>
			<th>Password</th>
			<th>Email</th>
			<th>Mobile</th>
		</tr>
		<c:forEach var="customer" items="${customerList}">
			<tr>
				<td>${customer.cid}</td>
				<td>${customer.userName}</td>
				<td>${customer.pass}</td>
				<td>${customer.email}</td>
				<td>${customer.mob}</td>
			</tr>
		</c:forEach>
	</table>


	<h2> ${msg} </h2>
	
	</div>
	<%-- Footer include --%>
	<jsp:include page="footer.jsp" />
</body>
</html>




</html>