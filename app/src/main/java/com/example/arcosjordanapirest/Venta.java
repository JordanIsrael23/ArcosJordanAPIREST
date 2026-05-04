package com.example.arcosjordanapirest;

import java.util.Date;
import java.util.List;

public class Venta {
    public int id;
    public Date fecha;
    public String cedula_cliente;
    public List<Detalle> detalles;
}
