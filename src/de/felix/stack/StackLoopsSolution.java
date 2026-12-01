package de.felix.stack;

import de.felix.Stack;

public class StackLoopsSolution {

    private Stack stapel;

    public StackLoopsSolution() {
        stapel = new Stack(10);
        fuelleStapelMitForSchleife();
    }

    public Stack getStapel() {
        return stapel;
    }

    public void fuelleStapelMitForSchleife() {
        for (int wert = 10; wert <= 40; wert += 10) {
            stapel.push(wert);
        }
    }

    public void pruefeLeerzustand() {
        System.out.println(stapel.isEmpty()
                ? "Der Stapel ist leer."
                : "Der Stapel ist nicht leer.");
    }

    public void zeigeOberstesElement() {
        if (stapel.isEmpty()) {
            System.out.println("Der Stapel ist leer.");
        } else {
            System.out.println("Oberstes Element: " + stapel.top());
        }
    }

    public void legeObenAuf(int wert) {
        stapel.push(wert);
    }

    public void entferneOberstesElement() {
        if (stapel.isEmpty()) {
            System.out.println("Der Stapel ist leer.");
        } else {
            System.out.println("Entfernt: " + stapel.pop());
        }
    }

    public void leereMitDoWhileSchleife() {
        if (stapel.isEmpty()) {
            System.out.println("Der Stapel ist leer.");
            return;
        }

        do {
            System.out.println("Entnommen: " + stapel.pop());
        } while (!stapel.isEmpty());
    }

    public void leereMitWhileSchleife() {
        while (!stapel.isEmpty()) {
            System.out.println("Entnommen: " + stapel.pop());
        }
    }
}
