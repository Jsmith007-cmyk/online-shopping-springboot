<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Admin - Products</title>
</head>
<body>

<h2>Admin Product List</h2>

<a href="/admin/products/add">Add New Product</a>
<br><br>

<table border="1" cellpadding="10">
    <tr>
        <th>Name</th>
        <th>Price</th>
        <th>Quantity</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="p" items="${products}">
        <tr>
            <td>${p.name}</td>
            <td>${p.price}</td>
            <td>${p.quantity}</td>
            <td>
                <a href="/admin/products/edit/${p.id}">Edit</a> |
                <a href="/admin/products/delete/${p.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>
