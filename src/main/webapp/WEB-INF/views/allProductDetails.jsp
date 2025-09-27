<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Amazon | Product List</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="resources/css/style.css">
</head>
<body>
	<%-- Header include --%>
	<jsp:include page="header.jsp" />

	<div class="list-container">
		<div class="page-container">
			<h2>Product List</h2>
			<table border="1" cellpadding="5" cellspacing="0">
				<tr>
					<th>Product ID</th>
					<th>Product Name</th>
					<th>Price</th>
					<th>Description</th>
					<th>Quantity</th>
					<th><i>--Update-- </i></th>
					<th><i>--Delete-- </i></th>
				</tr>

				<c:forEach var="product" items="${productList}">
					<tr>
						<td>${product.productId}</td>
						<td>${product.productName}</td>
						<td>${product.price}</td>
						<td>${product.category}</td>
						<td>${product.quantity}</td>
						<td><a href="/get-updateProductPage/${product.productId}">
								--Update-- </a></td>
						<td><a href="/delete-product"> --Delete-- </a></td>
					</tr>
				</c:forEach>
			</table>
			 
			<div class="btn-shop-product-container">
				<a class="btn-shop-product" href="/get-addProductPage">Add New
					Product →</a>
			</div>


			<h2>${msg}</h2>
		</div>
	</div>
	<%-- Footer include --%>
	<jsp:include page="footer.jsp" />

</body>
</html>
