package com.fdpfatima.modelo;

public class Pedido {

private int id;
private String fecha;
private double total;
private String estado;
private String nombreUsuario;
private String metodoPago;

public String getMetodoPago() {
return metodoPago;
}

public void setMetodoPago(String metodoPago) {
this.metodoPago = metodoPago;
}

public String getNombreUsuario() {
return nombreUsuario;
}

public void setNombreUsuario(String nombreUsuario) {
this.nombreUsuario = nombreUsuario;
}


public Pedido() {
}

public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}

public String getFecha() {
    return fecha;
}

public void setFecha(String fecha) {
    this.fecha = fecha;
}

public double getTotal() {
    return total;
}

public void setTotal(double total) {
    this.total = total;
}

public String getEstado() {
    return estado;
}

public void setEstado(String estado) {
    this.estado = estado;
}


}
