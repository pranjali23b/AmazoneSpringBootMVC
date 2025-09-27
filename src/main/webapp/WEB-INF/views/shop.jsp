<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Amazon | Home</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="resources/css/style.css">
</head>
<body>
	<%-- Header include --%>
	<jsp:include page="header.jsp" />

	<h2>Shop Products</h2>
	<div class="product-grid">
		<c:forEach var="product" items="${productList}">
			<div class="product-card">
				<img src="${product.imgPath}" alt="${product.productName}" />
				<div class="product-name">${product.productName}</div>
				<div class="price">₹${product.price}</div>
				<div class="category">${product.category}</div>
				<div class="quantity">In stock: ${product.quantity}</div>
				<a class="btn-addToCart" href="/add-to-cart/${product.productId}">Add
					to Cart →</a>
			</div>
		</c:forEach>
	</div>

	<div class="btn-shop-product-container">
		<a class="btn-shop-product" href="/shop-product">Let's Shop/Pay →</a>
	</div>


	<%-- Footer include --%>
	<jsp:include page="footer.jsp" />


</body>
</html>
