<html>
<head>
    <title>Add Product</title>
</head>
<body>

<h2>Add New Product</h2>

<form action="/admin/products/save" method="post">
    Name: <input type="text" name="name" required><br><br>
    Description: <input type="text" name="description"><br><br>
    Price: <input type="number" step="0.01" name="price" required><br><br>
    Quantity: <input type="number" name="quantity" required><br><br>

    <button type="submit">Save Product</button>
</form>

<br>
<a href="/admin/products">Back</a>

</body>
</html>
