package com.example.arcosjordanapirest;

public class Carrito {
    public int id_producto;
    public String nombre;
    public int cantidad;

    public Carrito(int id_producto, String nombre, int cantidad) {
        this.id_producto = id_producto;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }
}
