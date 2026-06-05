package com.fdpfatima.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.fdpfatima.db.ConexionDB;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/actualizarProducto")
public class ActualizarProducto extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            String nombre =
                    request.getParameter("nombre");

            double precio = Double.parseDouble(
                    request.getParameter("precio"));

            String imagen =
                    request.getParameter("imagen");

            Connection con = ConexionDB.conectar();

            String sql =
                "UPDATE productos SET nombre=?, precio=?, imagen=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setString(3, imagen);
            ps.setInt(4, id);

            ps.executeUpdate();

            response.sendRedirect("adminProductos");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}