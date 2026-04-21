package com.parcial2;

public class Mago extends Criatura implements Magico {

    private String hechizo;

    public Mago(String nombre, int salud, int fuerza, String hechizo) {
        super(nombre, salud, fuerza);
        this.hechizo = hechizo;
    }

    @Override
    public void atacar(Criatura objetivo) {
        lanzarHechizo(objetivo);
    }

    @Override
    public void defender(int daño) {
        salud = Math.max(0, salud - daño);
        System.out.println(nombre + " se protege, pero recibe " + daño + " de daño. Salud restante: " + salud);
    }

    @Override
    public void lanzarHechizo(Criatura objetivo) {
        System.out.println(nombre + " lanza un hechizo (" + hechizo + ") causando " + fuerza);
        objetivo.defender(fuerza);
    }

    @Override
    public void aprenderHechizo(String hechizo) {
        this.hechizo = hechizo;
    }
}


