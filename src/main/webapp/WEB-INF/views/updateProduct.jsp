<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Amz-Update Product</title>
</head>
<body>
	<h2>Update Product Details</h2>
	<form action="/update-product" method="post">
		<table>
			<tr>
				<td><label for="productId">Product ID:</label></td>
				<td><input type="number" id="productId" name="productId"
					value="${product.productId}" readonly 
					style="background-color: lightgrey;"
					></td>
			</tr>
			<tr>
				<td><label for="productName">Product Name:</label></td>
				<td><input type="text" id="productName" name="productName"
					value="${product.productName}"></td>
			</tr>
			<tr>
				<td><label for="price">Price:</label></td>
				<td><input type="number" step="0.01" id="price" name="price"
					value="${product.price}"></td>
			</tr>
			
			<tr>
				<td><label for="category">Category :</label></td>
				<td><input type="text" id="category" name="category"
					value="${product.category}"></td>
			</tr>
			 
			<tr>
				<td><label for="quantity">Quantity:</label></td>
				<td><input type="number" id="quantity" name="quantity"
					value="${product.quantity}"></td>
			</tr>
			<tr>
				<td colspan="2"><input type="submit" value="Update Product"></td>
			</tr>
		</table>
	</form>
</body>
</html>
