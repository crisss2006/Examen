package org.duoc.examen.model;

public final class Auto extends Vehiculo {
    private int puertas;

    public Auto() {
    }

    public Auto(int puertas) {
        this.puertas = puertas;
    }

    public Auto(int id, String tipo, String marca, String modelo, int anio, int precio, int stock, int puertas) {
        super(id, tipo, marca, modelo, anio, precio, stock);
        this.puertas = puertas;
        setTipo("Auto");
    }

    public int getPuertas() { return puertas; }
    public void setPuertas(int puertas) { this.puertas = puertas; }
}
