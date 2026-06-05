<%@ page import="com.fdpfatima.modelo.Producto" %>

<%
Producto p = (Producto) request.getAttribute("producto");

if(p == null){
    response.sendRedirect("productos");
    return;
}
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Editar Producto</title>
    <link rel="stylesheet" href="estilos/style.css">
</head>
<body>

<div class="login-container">

    <h2>Editar Producto</h2>

    <form action="actualizarProducto" method="post">

        <input
            type="hidden"
            name="id"
            value="<%= p.getId() %>">

        <input
            type="text"
            name="nombre"
            value="<%= p.getNombre() %>"
            required>

        <input
            type="number"
            step="0.01"
            name="precio"
            value="<%= p.getPrecio() %>"
            required>

        <input
            type="text"
            name="imagen"
            value="<%= p.getImagen() %>"
            required>

        <button type="submit">
            Actualizar Producto
        </button>

    </form>

</div>

</body>
</html>