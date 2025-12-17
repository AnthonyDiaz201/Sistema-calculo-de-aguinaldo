<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="pkg.connection.app.dataBaseHelper"%>

<%
    Connection con = dataBaseHelper.getConnection();
    String sql = "SELECT id_empleado, nombre FROM Empleados";
    PreparedStatement ps = con.prepareStatement(sql);
    ResultSet rs = ps.executeQuery();
%>

<h2>Calcular Aguinaldo</h2>

<form action="calcularaguinaldo" method="post">

    Empleado:
    <select name="idEmpleado" required>
        <% while (rs.next()) { %>
            <option value="<%= rs.getInt("id_empleado") %>">
                <%= rs.getString("nombre") %>
            </option>
        <% } %>
    </select>

    <br><br>

    Año:
    <input type="number" name="anio" required>

    <br><br>

    <button type="submit">Calcular</button>
</form>
