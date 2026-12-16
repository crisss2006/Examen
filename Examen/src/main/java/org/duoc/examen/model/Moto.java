package org.duoc.examen.model;

public final class Moto extends Vehiculo {
    private int cilindrada;

    public Moto() {
    }

    public Moto(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public Moto(int id, String tipo, String marca, String modelo, int anio, int precio, int stock, int cilindrada) {
        super(id, tipo, marca, modelo, anio, precio, stock);
        this.cilindrada = cilindrada;
        setTipo("Moto");
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
}
