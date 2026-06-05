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

@WebServlet("/adminPedidos")
public class AdminPedidos extends HttpServlet {

protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {

    ArrayList<Pedido> lista =
            new ArrayList<>();

    try {

        Connection con =
                ConexionDB.conectar();

        String sql =
            "SELECT p.*, u.nombre " +
            "FROM pedidos p " +
            "INNER JOIN usuarios u " +
            "ON p.usuario_id = u.id " +
            "ORDER BY p.fecha DESC";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()) {

        	
        	Pedido p = new Pedido();

        	p.setId(rs.getInt("id"));

        	p.setNombreUsuario(
        	    rs.getString("nombre"));

        	p.setFecha(
        	    rs.getString("fecha"));

        	p.setTotal(
        	    rs.getDouble("total"));

        	p.setEstado(
        	    rs.getString("estado"));

        	p.setMetodoPago(
        	    rs.getString("metodo_pago"));

        	lista.add(p);
        	

        	}


        request.setAttribute(
                "listaPedidos",
                lista);

        request.getRequestDispatcher(
                "adminPedidos.jsp")
                .forward(request,response);

    } catch(Exception e) {

        e.printStackTrace();
    }
}


}
