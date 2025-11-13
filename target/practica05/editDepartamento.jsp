<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Departamento" %>
<%
    Departamento d = (Departamento) request.getAttribute("departamento");
%>

<html>
<head>
    <title>Editar Departamento</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f4f4f4; }
        .form-container { background: #fff; padding: 15px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        input, button { margin: 5px; padding: 8px; }
        button { cursor: pointer; }
    </style>
</head>
<body>
<h1>Editar Departamento</h1>

<div class="form-container">
    <form action="DepartamentoServlet" method="post">
        <input type="hidden" name="accion" value="actualizar">
        <input type="hidden" name="id" value="<%= d.getClave() %>">
        <input type="text" name="nombre" placeholder="Nombre" value="<%= d.getNombre() %>" required>
        <button type="submit">Actualizar</button>
    </form>
</div>

</body>
</html>
