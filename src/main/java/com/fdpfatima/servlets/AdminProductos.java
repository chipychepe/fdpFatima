package com.fdpfatima.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.fdpfatima.db.ConexionDB;
import com.fdpfatima.modelo.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/adminProductos")
public class AdminProductos extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<Producto> lista = new ArrayList<>();

        try {

            Connection con = ConexionDB.conectar();

            String sql = "SELECT * FROM productos";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Producto p = new Producto();

                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setImagen(rs.getString("imagen"));

                lista.add(p);
            }

            request.setAttribute("productos", lista);

            request.getRequestDispatcher(
                    "adminProductos.jsp")
                    .forward(request, response);

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}