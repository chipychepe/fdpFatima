<%@ page import="java.util.ArrayList" %>
<%@ page import="com.fdpfatima.modelo.Producto" %>

<%
String rol = (String) session.getAttribute("rol");

if(rol == null || !rol.equals("ADMIN")){
    response.sendRedirect("index.jsp");
    return;
}

ArrayList<Producto> productos =
(ArrayList<Producto>) request.getAttribute("productos");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Administrar Productos</title>
    <link rel="stylesheet" href="estilos/style.css">
</head>
<body>

<div class="container">

    <h2 style="text-align:center; margin-top:40px;">
        Administración de Productos
    </h2>

    <div style="text-align:center; margin-bottom:20px;">
        <a href="formProducto.jsp" class="btn-1">
            Agregar Producto
        </a>
    </div>

    <table style="width:100%; color:white; text-align:center; border-collapse:collapse;">

        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Precio</th>
            <th>Editar</th>
            <th>Eliminar</th>
        </tr>

        <%
        if(productos != null){
            for(Producto p : productos){
        %>

        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getNombre() %></td>
            <td>$<%= p.getPrecio() %></td>

            <td>
                <a href="editarProducto?id=<%= p.getId() %>"
                   class="btn-1">
                    Editar
                </a>
            </td>

           <td>
    <a href="eliminarProducto?id=<%= p.getId() %>"
       class="btn-1"
       onclick="return confirm('¿Eliminar este producto?')">
        Eliminar
    </a>
      </td>
        </tr>

        <%
            }
        }
        %>

    </table>

</div>

</body>
</html>