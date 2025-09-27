<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Amazon | Home</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="resources/css/style.css">
</head>
<body>

<div class="page-container">

    <%-- Header include --%>
    <jsp:include page="header.jsp" />

    <div class="content-wrap">
        <h1 style="color: #fff; ">Welcome to Amazon ShopMate</h1>
        
        <div class="msg">${msg}</div>
    </div>

    <%-- Footer include --%>
    <jsp:include page="footer.jsp" />

</div>

</body>
</html>
