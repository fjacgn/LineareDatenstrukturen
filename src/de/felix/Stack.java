package de.felix;

public class Stack {
    private int[] daten;
    private int topIndex;

    public Stack(int kapazitaet) {
        daten = new int[kapazitaet];
        topIndex = -1; // -1 bedeutet, der Stack ist leer
    }

    // Element oben auflegen
    public void push(int wert) {
        if (topIndex == daten.length - 1) {
            throw new RuntimeException("Stack Overflow: Stapel ist voll!");
        }
        topIndex++;
        daten[topIndex] = wert;
    }

    // Oberstes Element entfernen und zurückgeben
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack Underflow: Stapel ist leer!");
        }
        int obersterWert = daten[topIndex];
        topIndex--;
        return obersterWert;
    }

    // Oberstes Element nur ansehen
    public int top() {
        if (isEmpty()) {
            throw new RuntimeException("Stack ist leer!");
        }
        return daten[topIndex];
    }

    // Prüfen, ob leer
    public boolean isEmpty() {
        return topIndex == -1;
    }
}
