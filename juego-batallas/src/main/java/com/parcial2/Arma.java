package com.parcial2;

public class Arma {
    private String nombre;
    private int dañoAdicional;

    public Arma(String nombre, int dañoAdicional) {
        this.nombre = nombre;
        this.dañoAdicional = dañoAdicional;
    }

    public void atacarConArma() {
        System.out.println("Usando arma: " + nombre);
    }

    public int getDañoAdicional() {
        return dañoAdicional;
    }
}


