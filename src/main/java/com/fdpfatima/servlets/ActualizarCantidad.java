package com.fdpfatima.servlets;

import java.io.IOException;
import java.util.ArrayList;

import com.fdpfatima.modelo.CarritoItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/actualizarCantidad")
public class ActualizarCantidad extends HttpServlet {


protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {

    int id =
        Integer.parseInt(request.getParameter("id"));

    String accion =
        request.getParameter("accion");

    HttpSession sesion =
            request.getSession();

    ArrayList<CarritoItem> carrito =
            (ArrayList<CarritoItem>)
            sesion.getAttribute("carrito");

    if(carrito != null) {

        for(CarritoItem item : carrito) {

            if(item.getProducto().getId() == id) {

                if(accion.equals("sumar")) {

                    item.setCantidad(
                        item.getCantidad() + 1
                    );

                } else if(accion.equals("restar")) {

                    if(item.getCantidad() > 1) {

                        item.setCantidad(
                            item.getCantidad() - 1
                        );
                    }
                }

                break;
            }
        }

        sesion.setAttribute(
                "carrito",
                carrito);
    }

    response.sendRedirect("carrito.jsp");
}


}
