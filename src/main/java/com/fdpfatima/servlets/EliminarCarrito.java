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

@WebServlet("/eliminarCarrito")
public class EliminarCarrito extends HttpServlet {

protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {

    int id =
        Integer.parseInt(request.getParameter("id"));

    HttpSession sesion =
            request.getSession();

    ArrayList<CarritoItem> carrito =
            (ArrayList<CarritoItem>)
            sesion.getAttribute("carrito");

    if(carrito != null) {

        for(int i = 0; i < carrito.size(); i++) {

            CarritoItem item = carrito.get(i);

            if(item.getProducto().getId() == id) {

                if(item.getCantidad() > 1) {

                    item.setCantidad(
                        item.getCantidad() - 1
                    );

                } else {

                    carrito.remove(i);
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
