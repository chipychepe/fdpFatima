<%@ page import="java.util.ArrayList" %>
<%@ page import="com.fdpfatima.modelo.Producto" %>

<%
ArrayList<Producto> productos =
(ArrayList<Producto>) request.getAttribute("productos");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Productos</title>
    <link rel="stylesheet" href="estilos/style.css">
</head>
<body>

<div class="container">

    <h2 style="text-align:center; margin-top:40px;">
        Nuestros Productos
    </h2>

    <div class="services">

        <%
        if(productos != null){

            for(Producto p : productos){
        %>

        <div class="services-1">

            <img src="img/<%= p.getImagen() %>"
                 alt="<%= p.getNombre() %>"
                 width="150">

            <h3>
                <%= p.getNombre() %>
            </h3>

            <p>
                $<%= p.getPrecio() %>
            </p>

        <a href="agregarCarrito?id=<%= p.getId() %>"
   class="btn-1">
    Agregar al carrito
</a>

        </div>

        <%
            }
        }
        %>

    </div>

</div>

</body>
</html>