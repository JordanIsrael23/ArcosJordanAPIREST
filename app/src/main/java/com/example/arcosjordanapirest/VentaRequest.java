package com.example.arcosjordanapirest;

import java.util.List;

public class VentaRequest {
    public String cedula_cliente;
    public List<Carrito> productos; // Tu lista del carrito

    public VentaRequest(String cedula, List<Carrito> productos) {
        this.cedula_cliente = cedula;
        this.productos = productos;
    }
}
