<%
String rol = (String) session.getAttribute("rol");

if(rol == null || !rol.equals("ADMIN")){
    response.sendRedirect("index.jsp");
    return;
}
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Agregar Producto</title>
    <link rel="stylesheet" href="estilos/style.css">
</head>
<body>

<div class="login-container">

    <h2>Agregar Producto</h2>

    <form action="agregarProducto" method="post">

        <input
            type="text"
            name="nombre"
            placeholder="Nombre del producto"
            required>

        <input
            type="number"
            step="0.01"
            name="precio"
            placeholder="Precio"
            required>

        <input
            type="text"
            name="imagen"
            placeholder="Imagen (ej: hamburguesa.jpg)"
            required>

        <button type="submit">
            Guardar Producto
        </button>

    </form>

</div>

</body>
</html>