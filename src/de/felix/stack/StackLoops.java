package de.felix.stack;

import de.felix.Stack;

public class StackLoops {

    private Stack stapel;

    public StackLoops() {
        stapel = new Stack(10);
    }

    public Stack getStapel() {
        return stapel;
    }

    public void fuelleStapelMitForSchleife() {
        /** Deine Aufgabe: Lege die Werte 10, 20, 30 und 40 mit einer for-Schleife auf den Stapel. */
    }

    public void pruefeLeerzustand() {
        /** Deine Aufgabe: Pruefe mit isEmpty(), ob der Stapel leer ist, und gib das Ergebnis aus. */
    }

    public void zeigeOberstesElement() {
        /** Deine Aufgabe: Gib das oberste Element mit top() aus, ohne es zu entfernen. */
    }

    public void legeObenAuf(int wert) {
        /** Deine Aufgabe: Lege wert mit push() auf den Stapel. */
    }

    public void entferneOberstesElement() {
        /** Deine Aufgabe: Gib das oberste Element aus und entferne es mit pop(). */
    }

    public void leereMitDoWhileSchleife() {
        /** Deine Aufgabe: Gib alle Elemente in LIFO-Reihenfolge aus und entferne sie mit einer do-while-Schleife. */
    }

    public void leereMitWhileSchleife() {
        /** Deine Aufgabe: Gib alle Elemente in LIFO-Reihenfolge aus und entferne sie mit einer while-Schleife. */
    }
}
