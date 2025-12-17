<%@page import="DAO.SalarioDao"%>
<%@page import="servicio.AguinaldoServicio"%>
<%@page import="modelo.Salario"%>
<%@page import="java.util.List"%>
<%
    String msg = null;
    List<Salario> salarios = null;
    double aguinaldo = -1;

    try {
        int idEmpleado = Integer.parseInt(request.getParameter("idEmpleado"));
        int anioActual = Integer.parseInt(request.getParameter("anioActual"));

        salarios = new SalarioDao().obtenerSalariosPeriodo(idEmpleado, anioActual);
        aguinaldo = new AguinaldoServicio().calcularAguinaldo(salarios);

        if (aguinaldo == -1) {
            msg = "No hay salarios registrados para el período (diciembre del año anterior a noviembre del año actual).";
        }
    } catch (Exception e) {
        msg = "Error al consultar o calcular: " + e.getMessage();
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Resultado</title>
</head>
<body>
    <h2>Resultado</h2>

    <% if (msg != null) { %>
        <p style="color:red;"><%= msg %></p>
    <% } %>

    <% if (salarios != null && !salarios.isEmpty()) { %>
        <h3>Salarios del período</h3>
        <table border="1" cellpadding="6">
            <tr>
                <th>Año</th>
                <th>Mes</th>
                <th>Salario bruto</th>
            </tr>
            <% for (Salario s : salarios) { %>
                <tr>
                    <td><%= s.getAnio() %></td>
                    <td><%= s.getMes() %></td>
                    <td><%= String.format("%.2f", s.getSalarioBruto()) %></td>
                </tr>
            <% } %>
        </table>

        <h3>Aguinaldo (promedio): <%= String.format("%.2f", aguinaldo) %></h3>
    <% } %>

    <br>
    <a href="index.jsp">Volver</a>
</body>
</html>
