package com.fdpfatima.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.fdpfatima.db.ConexionDB;
import com.fdpfatima.modelo.CarritoItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/confirmarPedido")
public class ConfirmarPedido extends HttpServlet {

protected void doPost(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession sesion = request.getSession();

    String metodoPago =
            request.getParameter("metodoPago");

    Integer idUsuario =
            (Integer) sesion.getAttribute("idUsuario");

    if(idUsuario == null) {

        response.sendRedirect("login.jsp");
        return;
    }

    ArrayList<CarritoItem> carrito =
            (ArrayList<CarritoItem>)
            sesion.getAttribute("carrito");

    if(carrito == null || carrito.isEmpty()) {

        response.sendRedirect("carrito.jsp");
        return;
    }

    try {

        Connection con = ConexionDB.conectar();

        double total = 0;

        for(CarritoItem item : carrito) {

            total += item.getSubtotal();
        }

        String sqlPedido =
            "INSERT INTO pedidos" +
            "(usuario_id,total,estado,metodo_pago)" +
            " VALUES(?,?,?,?)";

        PreparedStatement psPedido =
            con.prepareStatement(
                sqlPedido,
                PreparedStatement.RETURN_GENERATED_KEYS
            );

        psPedido.setInt(1, idUsuario);

        psPedido.setDouble(2, total);

        psPedido.setString(3, "PENDIENTE");

        psPedido.setString(4, metodoPago);

        psPedido.executeUpdate();

        ResultSet rs =
                psPedido.getGeneratedKeys();

        int idPedido = 0;

        if(rs.next()) {

            idPedido = rs.getInt(1);
        }

        String sqlDetalle =
            "INSERT INTO detalle_pedido" +
            "(pedido_id,producto_id,cantidad,precio)" +
            " VALUES(?,?,?,?)";

        PreparedStatement psDetalle =
                con.prepareStatement(sqlDetalle);

        for(CarritoItem item : carrito) {

            psDetalle.setInt(1, idPedido);

            psDetalle.setInt(
                    2,
                    item.getProducto().getId());

            psDetalle.setInt(
                    3,
                    item.getCantidad());

            psDetalle.setDouble(
                    4,
                    item.getProducto().getPrecio());

            psDetalle.executeUpdate();
        }

        sesion.removeAttribute("carrito");

        response.sendRedirect("confirmacion.jsp");

    } catch(Exception e) {

        e.printStackTrace();
    }
}


}
