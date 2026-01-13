<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Products</title>
    <style>
        table { border-collapse: collapse; width: 80%; }
        th, td { border: 1px solid #ccc; padding: 10px; }
        th { background-color: #f2f2f2; }
        a { text-decoration: none; }
    </style>
</head>
<body>

<h2>Available Products</h2>

<table>
    <tr>
        <th>Name</th>
        <th>Description</th>
        <th>Price</th>
        <th>Action</th>
    </tr>

    <c:forEach var="product" items="${products}">
        <tr>
            <td>${product.name}</td>
            <td>${product.description}</td>
            <td>₹ ${product.price}</td>
            <td>
                <a href="/cart/add/${product.id}">Add to Cart</a>
            </td>
        </tr>
    </c:forEach>
</table>

<br>
<a href="/cart">Go to Cart</a>

</body>
</html>
