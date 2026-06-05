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
    <title>Mis Pedidos</title>

<link rel="stylesheet"
      href="estilos/style.css">


</head>

<body>

<div class="container">

<h2 style="text-align:center; margin-top:40px;">
    Mis Pedidos
</h2>

<table style="width:100%;
              color:white;
              text-align:center;">

    <tr>

        <th>ID</th>
        <th>Fecha</th>
        <th>Total</th>
        <th>Estado</th>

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
            <%= p.getFecha() %>
        </td>

        <td>
            $<%= p.getTotal() %>
        </td>

        <td>
            <%= p.getEstado() %>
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
