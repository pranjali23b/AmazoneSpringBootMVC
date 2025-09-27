<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Amz-Add Product</title>
<link rel="stylesheet" href="resources/css/style.css">

</head>
<body>

	<%-- Header include --%>
	<jsp:include page="header.jsp" />

	<div class="add-product-container">
		<h2>Add new Product</h2>
		<form action="/add-product" method="post">
			<table>
				<tr>
					<td><label for="productId">Product ID:</label></td>
					<td><input type="number" id="productId" name="productId"></td>
				</tr>
				<tr>
					<td><label for="productName">Product Name:</label></td>
					<td><input type="text" id="productName" name="productName"></td>
				</tr>

				<tr>
					<td><label for="category">Product Category:</label></td>
					<td><input type="text" id="category" name="category"></td>
				</tr>

				<tr>
					<td><label for="price">Price:</label></td>
					<td><input type="number" step="0.01" id="price" name="price"></td>
				</tr>

				<tr>
					<td><label for="quantity">Quantity:</label></td>
					<td><input type="number" id="quantity" name="quantity"></td>
				</tr>
				<tr>
					<td colspan="2"><input type="submit" value="Add Product"></td>
				</tr>
			</table>
			
			
		</form>
	</div>
</body>
</html>
