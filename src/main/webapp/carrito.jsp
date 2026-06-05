<%@ page import="java.util.ArrayList" %>
<%@ page import="com.fdpfatima.modelo.CarritoItem" %>

<%
ArrayList<CarritoItem> carrito =
(ArrayList<CarritoItem>) session.getAttribute("carrito");

double total = 0;
%>

<!DOCTYPE html>

<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Mi Carrito</title>

<link rel="stylesheet"
      href="estilos/style.css">

</head>

<body>

<div class="container">

<h2 style="text-align:center; margin-top:40px;">
    Mi Carrito
</h2>

<table style="width:100%;
              color:white;
              text-align:center;">

    <tr>

        <th>Producto</th>
        <th>Cantidad</th>
        <th>Precio</th>
        <th>Subtotal</th>
        <th>Acción</th>

    </tr>

    <%
    if(carrito != null){

        for(CarritoItem item : carrito){

            total += item.getSubtotal();
    %>

    <tr>

        <td>
            <%= item.getProducto().getNombre() %>
        </td>

        <td>

            <a class="btn-1"
               href="actualizarCantidad?id=<%= item.getProducto().getId() %>&accion=restar">

               -

            </a>

            <span style="margin:0 10px;">
                <%= item.getCantidad() %>
            </span>

            <a class="btn-1"
               href="actualizarCantidad?id=<%= item.getProducto().getId() %>&accion=sumar">

               +

            </a>

        </td>

        <td>
            $<%= item.getProducto().getPrecio() %>
        </td>

        <td>
            $<%= item.getSubtotal() %>
        </td>

        <td>

            <a class="btn-1"
               href="eliminarCarrito?id=<%= item.getProducto().getId() %>">

               Eliminar

            </a>

        </td>

    </tr>

    <%
        }
    }
    %>

</table>

<br>

<h3 style="text-align:center; color:white;">
    Total: $<%= total %>
</h3>

<form action="confirmarPedido"
      method="post"
      style="text-align:center; margin-top:20px;">

    <div style="color:white;">

        <h3>Método de Pago</h3>

        <label>

            <input type="radio"
                   name="metodoPago"
                   value="EFECTIVO"
                   checked>

            Efectivo

        </label>

        <br><br>

        <label>

            <input type="radio"
                   name="metodoPago"
                   value="TRANSFERENCIA"
                   onclick="mostrarTransferencia()">

            Transferencia

        </label>

        <div id="datosTransferencia"
             style="display:none;
                    margin-top:20px;">

            <p>

                Alias:
                fdp.fatima.mp

            </p>

            <p>

                CBU:
                0000003100000000000000

            </p>

            <p>

                Titular:
                Fatima

            </p>

        </div>

    </div>

    <br>

    <button class="btn-1">

        Confirmar Pedido

    </button>

</form>


</div>

<script>

function mostrarTransferencia(){

    document.getElementById(
        "datosTransferencia"
    ).style.display = "block";
}

</script>

</body>
</html>
