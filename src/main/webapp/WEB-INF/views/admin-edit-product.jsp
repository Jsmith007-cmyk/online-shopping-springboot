<html>
<head>
    <title>Edit Product</title>
</head>
<body>

<h2>Edit Product</h2>

<form action="/admin/products/save" method="post">
    <input type="hidden" name="id" value="${product.id}">

    Name: <input type="text" name="name" value="${product.name}" required><br><br>
    Description: <input type="text" name="description" value="${product.description}"><br><br>
    Price: <input type="number" step="0.01" name="price" value="${product.price}" required><br><br>
    Quantity: <input type="number" name="quantity" value="${product.quantity}" required><br><br>

    <button type="submit">Update Product</button>
</form>

<br>
<a href="/admin/products">Back</a>

</body>
</html>
