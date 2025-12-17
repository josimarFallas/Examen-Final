<%@page import="DAO.EmpleadoDao"%>
<%@page import="java.util.Map"%>
<%
    Map<Integer,String> empleados = null;
    String error = null;

    try {
        empleados = new EmpleadoDao().listarEmpleados();
    } catch (Exception e) {
        error = "Error cargando empleados: " + e.getMessage();
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Calcular Aguinaldo</title>
</head>
<body>
    <h2>Calcular Aguinaldo</h2>

    <% if (error != null) { %>
        <p style="color:red;"><%= error %></p>
    <% } %>

    <form action="resultado.jsp" method="post">
        <label>Empleado:</label>
        <select name="idEmpleado" required>
            <% if (empleados != null && !empleados.isEmpty()) {
                   for (Map.Entry<Integer,String> emp : empleados.entrySet()) { %>
                        <option value="<%= emp.getKey() %>"><%= emp.getValue() %></option>
            <%     }
               } else { %>
                    <option value="">(Sin empleados)</option>
            <% } %>
        </select>

        <br><br>

        <label>Año actual:</label>
        <input type="number" name="anioActual" required placeholder="2025" min="1900" max="2100">

        <br><br>
        <button type="submit">Calcular</button>
    </form>
</body>
</html>
