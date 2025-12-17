<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.salario"%>

<%
    ArrayList<salario> salarios = (ArrayList<salario>) request.getAttribute("salarios");
    double aguinaldo = (double) request.getAttribute("aguinaldo");
%>

<h2>Resultado del Aguinaldo</h2>

<% if (salarios.isEmpty()) { %>
    <p>No existen salarios registrados para este período.</p>
<% } else { %>

<table border="1">
    <tr>
        <th>Mes</th>
        <th>Año</th>
        <th>Monto</th>
    </tr>

    <% for (salario s : salarios) { %>
    <tr>
        <td><%= s.getMes() %></td>
        <td><%= s.getAnio() %></td>
        <td>₡<%= s.getMonto() %></td>
    </tr>
    <% } %>
</table>

<p><strong>Aguinaldo calculado:</strong> ₡<%= aguinaldo %></p>

<% } %>

<br>
<a href="index.jsp">Volver</a>
