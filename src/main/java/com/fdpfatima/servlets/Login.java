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
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("usuario");
        String password = request.getParameter("password");

        try {

            Connection con = ConexionDB.conectar();

            String sql =
                "SELECT * FROM usuarios WHERE nombre=? AND password=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                HttpSession sesion = request.getSession();

                sesion.setAttribute("idUsuario",
                        rs.getInt("id"));

                sesion.setAttribute("usuario",
                        rs.getString("nombre"));

                sesion.setAttribute("rol",
                        rs.getString("rol"));

                if(rs.getString("rol").equals("ADMIN")) {

                    response.sendRedirect("admin.jsp");

                } else {

                    response.sendRedirect("index.jsp");

                }

            } else {

                response.sendRedirect("login.jsp?error=1");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}