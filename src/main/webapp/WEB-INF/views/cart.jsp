<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Cart</title>
    <style>
        table { border-collapse: collapse; width: 70%; }
        th, td { border: 1px solid #ccc; padding: 10px; }
        th { background-color: #f2f2f2; }
    </style>
</head>
<body>

<h2>Your Cart</h2>

<table>
    <tr>
        <th>Product</th>
        <th>Price</th>
        <th>Action</th>
    </tr>

    <c:set var="total" value="0"/>

    <c:forEach var="item" items="${cartItems}">
        <tr>
            <td>${item.product.name}</td>
            <td>₹ ${item.product.price}</td>
            <td>
                <a href="/cart/remove/${item.id}">Remove</a>
            </td>
        </tr>
        <c:set var="total" value="${total + item.product.price}"/>
    </c:forEach>

</table>

<h3>Total Amount: ₹ ${total}</h3>

<br>
<a href="/order/place">Place Order</a>
<br><br>
<a href="/products">Back to Products</a>

</body>
</html>
