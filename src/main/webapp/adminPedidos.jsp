<%@ page import="java.util.ArrayList" %>
<%@ page import="com.fdpfatima.modelo.Pedido" %>

<%
ArrayList<Pedido> lista =
(ArrayList<Pedido>)
request.getAttribute("listaPedidos");
%>

<!DOCTYPE html>

<html lang="es">
<head>
    <meta charset="UTF-8">

<title>Admin Pedidos</title>

<link rel="stylesheet"
      href="estilos/style.css">

</head>

<body>

<div class="container">

<h2 style="text-align:center; margin-top:40px;">
    Panel Pedidos
</h2>

<table style="width:100%;
              color:white;
              text-align:center;">

    <tr>

        <th>ID</th>
        <th>Usuario</th>
        <th>Fecha</th>
        <th>Total</th>
        <th>Estado</th>
        <th>Pago</th>
        <th>Acción</th>

    </tr>

    <%
    if(lista != null){

        for(Pedido p : lista){
    %>

    <tr>

        <td>
            <%= p.getId() %>
        </td>

        <td>
            <%= p.getNombreUsuario() %>
        </td>

        <td>
            <%= p.getFecha() %>
        </td>

        <td>
            $<%= p.getTotal() %>
        </td>

        <td>
            <%= p.getEstado() %>
        </td>
      <td>
    <%= p.getMetodoPago() %>
</td>


        <td>

            <a class="btn-1"
               href="cambiarEstado?id=<%= p.getId() %>">

               Cambiar Estado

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
