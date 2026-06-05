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
    <title>Panel Administrador</title>
    <link rel="stylesheet" href="estilos/style.css">
</head>
<body>

<div class="login-container">

   <h2>Panel de Administración</h2>

    <p>
        Bienvenido Administrador.
    </p>

  <a href="adminProductos" class="btn-1" style="color:#400e00;">
    Gestionar Productos
</a>

<br><br>

<a href="adminPedidos" class="btn-1" style="color:#400e00;">
    Ver Pedidos
</a>

<br><br>

<a href="index.jsp" class="btn-1" style="color:#400e00;">
    Volver al Inicio
</a>

</div>

</body>
</html>