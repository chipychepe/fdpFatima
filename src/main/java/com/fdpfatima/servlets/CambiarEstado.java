package com.fdpfatima.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.fdpfatima.db.ConexionDB;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cambiarEstado")
public class CambiarEstado extends HttpServlet {

protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {

    int id =
        Integer.parseInt(request.getParameter("id"));

    try {

        Connection con =
                ConexionDB.conectar();

        String estadoActual = "";

        String sqlBuscar =
            "SELECT estado FROM pedidos WHERE id=?";

        PreparedStatement psBuscar =
                con.prepareStatement(sqlBuscar);

        psBuscar.setInt(1, id);

        ResultSet rs =
                psBuscar.executeQuery();

        if(rs.next()) {

            estadoActual =
                rs.getString("estado");
        }

        String nuevoEstado = "";

        if(estadoActual.equals("PENDIENTE")) {

            nuevoEstado = "ENVIADO";

        } else if(estadoActual.equals("ENVIADO")) {

            nuevoEstado = "ENTREGADO";

        } else {

            nuevoEstado = "PENDIENTE";
        }

        String sqlUpdate =
            "UPDATE pedidos SET estado=? WHERE id=?";

        PreparedStatement psUpdate =
                con.prepareStatement(sqlUpdate);

        psUpdate.setString(1, nuevoEstado);

        psUpdate.setInt(2, id);

        psUpdate.executeUpdate();

        response.sendRedirect("adminPedidos");

    } catch(Exception e) {

        e.printStackTrace();
    }
}

}
