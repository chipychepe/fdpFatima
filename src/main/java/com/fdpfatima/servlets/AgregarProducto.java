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

@WebServlet("/agregarProducto")
public class AgregarProducto extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");

        double precio = Double.parseDouble(
                request.getParameter("precio"));

        String imagen = request.getParameter("imagen");

        try {

            Connection con = ConexionDB.conectar();

            String sql =
                "INSERT INTO productos(nombre,precio,imagen) VALUES(?,?,?)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setString(3, imagen);

            ps.executeUpdate();

            response.sendRedirect("admin.jsp");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}