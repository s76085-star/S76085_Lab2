<%-- 
    Document   : view
    Created on : 7 Apr 2026, 8:47:53 pm
    Author     : Hp
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%@ page import="java.util.*, com.lab.model.Product" %>

<h2>Product List</h2>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Category</th>
    <th>Price</th>
    <th>Quantity</th>
    <th>Action</th>
</tr>

<%
List<Product> list = (List<Product>) request.getAttribute("list");
for(Product p : list){
%>
<tr>
    <td><%= p.getId() %></td>
    <td><%= p.getName() %></td>
    <td><%= p.getCategory() %></td>
    <td><%= p.getPrice() %></td>
    <td><%= p.getQuantity() %></td>
    <td>
        <a href="delete?id=<%=p.getId()%>">Delete</a>
    </td>
</tr>
<% } %>

</table>

<a href="index.html">Add New Product</a>
    </body>
</html>
