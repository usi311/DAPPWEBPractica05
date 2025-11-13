<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Empleado" %>
<%@ page import="model.Departamento" %>

<%
    List<Empleado> empleados = (List<Empleado>) request.getAttribute("empleados");
    List<Departamento> departamentos = (List<Departamento>) request.getAttribute("departamentos");
%>

<html>
<head>
    <title>Gestión de Empleados y Departamentos</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 20px;
        }

        h1, h2 {
            color: #333;
        }

        .form-container {
            background: #fff;
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }

        .form-container input, .form-container select, .form-container button {
            margin: 5px 0;
            padding: 8px;
            width: 200px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 30px;
        }

        table th, table td {
            padding: 10px;
            border-bottom: 1px solid #ddd;
            text-align: left;
        }

        table th {
            background-color: #333;
            color: white;
        }

        .btn {
            padding: 5px 10px;
            color: #fff;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        .btn-delete {
            background-color: #e74c3c;
        }

        .btn-edit {
            background-color: #3498db;
        }
    </style>
</head>
<body>

<h1>Gestión de Empleados</h1>

<div class="form-container">
    <h2>Agregar Empleado</h2>
    <form action="EmpleadoServlet" method="post">
        <input type="hidden" name="action" value="add">
        <input type="text" name="nombre" placeholder="Nombre" required>
        <input type="text" name="direccion" placeholder="Dirección" required>
        <input type="text" name="telefono" placeholder="Teléfono" required>
        <select name="departamento" required>
            <option value="">--Selecciona Departamento--</option>
            <% if (departamentos != null) {
                for (Departamento d : departamentos) { %>
                    <option value="<%= d.getClave() %>"><%= d.getNombre() %></option>
            <% } } %>
        </select>
        <button type="submit">Agregar</button>
    </form>
</div>

<table>
    <tr>
        <th>Clave</th>
        <th>Nombre</th>
        <th>Dirección</th>
        <th>Teléfono</th>
        <th>Departamento</th>
        <th>Acciones</th>
    </tr>
    <% if (empleados != null) {
        for (Empleado e : empleados) { %>
            <tr>
                <td><%= e.getClave() %></td>
                <td><%= e.getNombre() %></td>
                <td><%= e.getDireccion() %></td>
                <td><%= e.getTelefono() %></td>
                <td><%= e.getDepartamento() != null ? e.getDepartamento().getNombre() : "" %></td>
                <td>
                    <!-- Botón Editar -->
                    <form action="EmpleadoServlet" method="get" style="display:inline;">
                        <input type="hidden" name="action" value="edit">
                        <input type="hidden" name="id" value="<%= e.getClave() %>">
                        <button class="btn btn-edit">Editar</button>
                    </form>
                    <!-- Botón Eliminar -->
                    <form action="EmpleadoServlet" method="get" style="display:inline;">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= e.getClave() %>">
                        <button class="btn btn-delete">Eliminar</button>
                    </form>
                </td>
            </tr>
    <% } } %>
</table>

<h1>Gestión de Departamentos</h1>

<div class="form-container">
    <h2>Agregar Departamento</h2>
    <form action="DepartamentoServlet" method="post">
        <input type="hidden" name="action" value="add">
        <input type="text" name="nombre" placeholder="Nombre del Departamento" required>
        <button type="submit">Agregar</button>
    </form>
</div>

<table>
    <tr>
        <th>Clave</th>
        <th>Nombre</th>
        <th>Acciones</th>
    </tr>
    <% if (departamentos != null) {
        for (Departamento d : departamentos) { %>
            <tr>
                <td><%= d.getClave() %></td>
                <td><%= d.getNombre() %></td>
                <td>
                    <!-- Botón Editar -->
                    <form action="DepartamentoServlet" method="get" style="display:inline;">
                        <input type="hidden" name="action" value="edit">
                        <input type="hidden" name="id" value="<%= d.getClave() %>">
                        <button class="btn btn-edit">Editar</button>
                    </form>
                    <!-- Botón Eliminar -->
                    <form action="DepartamentoServlet" method="get" style="display:inline;">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= d.getClave() %>">
                        <button class="btn btn-delete">Eliminar</button>
                    </form>
                </td>
            </tr>
    <% } } %>
</table>

</body>
</html>
