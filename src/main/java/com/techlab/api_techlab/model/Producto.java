package com.techlab.api_techlab.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;



@Entity 
public class Producto {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)    
    private int id;

    @NotBlank(message = "El nombre es OBLIGATORIO.")
    private String nombre;

    @NotNull(message = "El precio es OBLIGATORIO.")
    @PositiveOrZero(message = "El precio debe ser mayor o igual a 0")
    private BigDecimal precio;

    @PositiveOrZero(message = "El stock no puede ser NEGATIVO.")
    private int stock;
    
    @ManyToOne
    @JoinColumn (name = "categoria_id")
    private Categoria categoria;
    
    public Producto(String nombre, BigDecimal precio, int stock, Categoria categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }
    
    public Producto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    
    @Override
    public String toString() {
        String nombreCategoria = (categoria != null)? categoria.getNombre() : "sin categoria";
        return "ID: " + id +
                " | " + nombre +
                " | $" + precio +
                " | Stock: " + stock +
                " | Categoría: " + nombreCategoria;
    }

    public void mostrar() {
        System.out.println(this);
    }
}