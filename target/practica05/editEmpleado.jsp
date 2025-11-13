<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Empleado" %>
<%@ page import="model.Departamento" %>
<%@ page import="java.util.List" %>
<%
    Empleado e = (Empleado) request.getAttribute("empleado");
    List<Departamento> departamentos = (List<Departamento>) request.getAttribute("departamentos");
%>

<html>
<head>
    <title>Editar Empleado</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f4f4f4; }
        .form-container { background: #fff; padding: 15px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        input, select, button { margin: 5px; padding: 8px; }
        button { cursor: pointer; }
    </style>
</head>
<body>
<h1>Editar Empleado</h1>

<div class="form-container">
    <form action="EmpleadoServlet" method="post">
        <input type="hidden" name="accion" value="actualizar">
        <input type="hidden" name="id" value="<%= e.getClave() %>">
        <input type="text" name="nombre" placeholder="Nombre" value="<%= e.getNombre() %>" required>
        <input type="text" name="direccion" placeholder="Dirección" value="<%= e.getDireccion() %>" required>
        <input type="text" name="telefono" placeholder="Teléfono" value="<%= e.getTelefono() %>" required>
        <select name="departamento" required>
            <% for (Departamento d : departamentos) { %>
                <option value="<%= d.getClave() %>" <%= d.getClave().equals(e.getDepartamento().getClave()) ? "selected" : "" %>>
                    <%= d.getNombre() %>
                </option>
            <% } %>
        </select>
        <button type="submit">Actualizar</button>
    </form>
</div>

</body>
</html>
