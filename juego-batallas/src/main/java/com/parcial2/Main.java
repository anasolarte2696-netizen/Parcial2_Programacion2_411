package com.parcial2;

public class Main {

    public static void main(String[] args) {

        Criatura mago = new Mago("Merlín", 80, 15, "Rayo");
        Criatura dragon = new Dragon("Smaug", 150, 25, "Rojas");

        Guerrero guerrero = new Guerrero("Aragorn", 120, 20);
        Arma espada = new Arma("Andúril", 10);
        guerrero.equiparArma(espada);

        simularBatalla(mago, dragon);
    }

    public static void simularBatalla(Criatura c1, Criatura c2) {

        int turno = 1;

        System.out.println("⚔️ COMIENZA EL DUELO: " + c1.getNombre() + " vs " + c2.getNombre());

        while (c1.estaViva() && c2.estaViva()) {

            System.out.println("---- TURNO " + turno + " ----");

            c1.atacar(c2);

            if (c2.estaViva()) {
                c2.atacar(c1);
            }

            turno++;
        }

        Criatura ganador = c1.estaViva() ? c1 : c2;

        System.out.println("\n🏆 EL GANADOR ES: " + ganador.getNombre());
    }
}