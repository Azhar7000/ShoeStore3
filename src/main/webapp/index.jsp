<%
    // 'session' is an implicit JSP variable (type HttpSession)
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Welcome</title>
</head>
<body>

<h2>Welcome, <%= session.getAttribute("user") %>!</h2>
<p>You are now logged in.</p>

<p><a href="shoes.jsp">Go to Shoe Order Page</a></p>
<p><a href="product_create.jsp">Create Product</a></p>
<p><a href="product_read.jsp">Read Product</a></p>
<p><a href="product_delete.jsp">Delete Product</a></p>
<p><a href="product_update.jsp">Update Product</a></p>


<a href="logout">Logout</a>

</body>
</html>