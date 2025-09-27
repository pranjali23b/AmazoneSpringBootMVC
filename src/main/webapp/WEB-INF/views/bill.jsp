<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%><%@ taglib
	uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Bill Summary</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="resources/css/style.css">
</head>
<body>
	<%-- Header include --%>
	<jsp:include page="header.jsp" />
	<div class="page-container">
		<div class="bill-container">
			<h2>Billing Summary</h2>
			<div class="bill-info">
				<p>
					<strong>Bill ID:</strong> ${bill.billId}
				</p>
				<p>
					<strong>Total Amount:</strong> ₹${bill.totalBill}
				</p>
			</div>

			<table class="bill-table">
				<thead>
					<tr>
						<th>Product Name</th>
						<th>Category</th>
						<th>Price (₹)</th>
						<th>Quantity</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="product" items="${productCartList}">
						<tr>
							<td>${product.productName}</td>
							<td>${product.category}</td>
							<td>${product.price}</td>
							<td>${product.quantity}</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
		
		<div>
			<a class="btn-shop-product" href="/shop-againPage">→ Shop again →</a>
		</div>
		
	</div>

	<%-- Footer include --%>
	<jsp:include page="footer.jsp" />

</body>
</html>
