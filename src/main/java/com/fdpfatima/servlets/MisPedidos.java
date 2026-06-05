package com.fdpfatima.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.fdpfatima.db.ConexionDB;
import com.fdpfatima.modelo.Pedido;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/misPedidos")
public class MisPedidos extends HttpServlet {


protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession sesion = request.getSession();

    Integer idUsuario =
            (Integer) sesion.getAttribute("idUsuario");

    if(idUsuario == null){

        response.sendRedirect("login.jsp");
        return;
    }

    ArrayList<Pedido> lista =
            new ArrayList<>();

    try {

        Connection con =
                ConexionDB.conectar();

        String sql =
            "SELECT * FROM pedidos " +
            "WHERE usuario_id=? " +
            "ORDER BY fecha DESC";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, idUsuario);

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()){

            Pedido p = new Pedido();

            p.setId(rs.getInt("id"));

            p.setFecha(
                rs.getString("fecha"));

            p.setTotal(
                rs.getDouble("total"));

            p.setEstado(
                rs.getString("estado"));

            lista.add(p);
        }

        request.setAttribute(
                "listaPedidos",
                lista);

        request.getRequestDispatcher(
                "misPedidos.jsp")
                .forward(request,response);

    } catch(Exception e){

        e.printStackTrace();
    }
}


}
