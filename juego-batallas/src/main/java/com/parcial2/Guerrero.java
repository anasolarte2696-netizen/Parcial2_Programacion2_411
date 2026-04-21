package com.parcial2;

public class Guerrero extends Criatura {

    
    private Arma arma;

    public Guerrero(String nombre, int salud, int fuerza) {
        super(nombre, salud, fuerza);
    }

    public void equiparArma(Arma arma) {
        this.arma = arma;
    }

    @Override
    public void atacar(Criatura objetivo) {
        int dañoTotal = fuerza;

        if (arma != null) {
            dañoTotal += arma.getDañoAdicional();
            arma.atacarConArma();
        }

        System.out.println(nombre + " ataca causando " + dañoTotal + " de daño.");
        objetivo.defender(dañoTotal);
    }

    @Override
    public void defender(int daño) {
        salud = Math.max(0, salud - daño);
        System.out.println(nombre + " recibe " + daño + " de daño. Salud restante: " + salud);
    }
}