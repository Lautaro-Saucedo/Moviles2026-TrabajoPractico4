package com.example.trabajopractico4.modelo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.SortedSet;

public class Producto {

    public static List<Producto> lista = new ArrayList<>();

    private int codigo;
    private String nombre,descripcion;
    private double precio;

    public Producto(int codigo, String nombre, String descripcion, double precio) {
        this.codigo = codigo;
        this.nombre=nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public static List<Producto> getLista(){
        return lista;
    }

    public static void iniciarLista(){
        lista.add(new Producto(1, "Laptop Lenovo", "Laptop 14 pulgadas, 8GB RAM, 256GB SSD", 850.00));
        lista.add(new Producto(2, "Mouse Logitech", "Mouse inalámbrico con receptor USB", 25.50));
        lista.add(new Producto(3, "Teclado Redragon", "Teclado mecánico retroiluminado", 60.00));
        lista.add(new Producto(4, "Monitor Samsung", "Monitor 24 pulgadas Full HD", 180.99));
        lista.add(new Producto(5, "Auriculares Sony", "Auriculares con cancelación de ruido", 120.75));
        lista.add(new Producto(6, "Disco SSD Kingston", "SSD 480GB SATA III", 55.20));
        lista.add(new Producto(7, "Memoria RAM Corsair", "8GB DDR4 3200MHz", 40.00));
        lista.add(new Producto(8, "Webcam Logitech", "Webcam HD 1080p con micrófono", 70.30));
        lista.add(new Producto(9, "Impresora HP", "Impresora multifunción WiFi", 150.00));
        lista.add(new Producto(10, "Tablet Samsung", "Tablet 10 pulgadas, 64GB almacenamiento", 210.45));
        lista.sort(Comparator.comparing(Producto::getDescripcion));
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return codigo == producto.codigo;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigo);
    }
}
