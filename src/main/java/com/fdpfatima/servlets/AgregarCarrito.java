package com.fdpfatima.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.fdpfatima.db.ConexionDB;
import com.fdpfatima.modelo.CarritoItem;
import com.fdpfatima.modelo.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/agregarCarrito")
public class AgregarCarrito extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        try {

            Connection con = ConexionDB.conectar();

            String sql =
                "SELECT * FROM productos WHERE id=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                Producto p = new Producto();

                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setImagen(rs.getString("imagen"));

                HttpSession sesion =
                        request.getSession();

                ArrayList<CarritoItem> carrito =
                        (ArrayList<CarritoItem>)
                        sesion.getAttribute("carrito");

                if(carrito == null) {
                    carrito = new ArrayList<>();
                }

                boolean existe = false;

                for(CarritoItem item : carrito) {

                    if(item.getProducto().getId()
                            == p.getId()) {

                        item.setCantidad(
                                item.getCantidad() + 1);

                        existe = true;
                        break;
                    }
                }

                if(!existe) {

                    carrito.add(
                        new CarritoItem(p, 1));
                }

                sesion.setAttribute(
                        "carrito",
                        carrito);
            }

            response.sendRedirect("productos");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}