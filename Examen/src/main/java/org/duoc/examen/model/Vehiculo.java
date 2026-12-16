package org.duoc.examen.model;

public abstract class Vehiculo {
    private int id;
    private String tipo, marca, modelo;
    private int anio;
    private int precio;
    private int stock;

    public Vehiculo() {
    }

    public Vehiculo(int id, String tipo, String marca, String modelo, int anio, int precio, int stock) {
        this.id = id;
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }


    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }


    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }


    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }


    public int getPrecio() { return precio; }
    public void setPrecio(int precio) { this.precio = precio; }


    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getPuertas() {
        return 0;
    }

    public int getCilindrada() {
        return 0;
    }











}
