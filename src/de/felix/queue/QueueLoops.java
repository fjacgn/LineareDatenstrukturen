package de.felix.queue;

import de.felix.Queue;

public class QueueLoops {

    private Queue warteschlange;

    public QueueLoops() {
        warteschlange = new Queue();
        warteschlange.enqueue("Ford");
        warteschlange.enqueue("Arthur");
        warteschlange.enqueue("Zaphod");
        warteschlange.enqueue("Spock");
    }

    public Queue getWarteschlange() {
        return warteschlange;
    }

    public void pruefeLeerzustand() {
        /** Deine Aufgabe: Pruefe mit isEmpty(), ob die Warteschlange leer ist, und gib das Ergebnis aus. */
    }

    public void zeigeVorderstesElement() {
        /** Deine Aufgabe: Gib das vorderste Element mit front() aus, ohne es zu entfernen. */
    }

    public void fuegeElementEin(String element) {
        /** Deine Aufgabe: Fuege element mit enqueue() hinten in die Warteschlange ein. */
    }

    public void entferneVorderstesElement() {
        /** Deine Aufgabe: Gib das vorderste Element aus und entferne es mit dequeue(). */
    }

    public void verarbeiteWarteschlange() {
        /** Deine Aufgabe: Gib alle Elemente in FIFO-Reihenfolge aus und entferne sie. Verwende eine while-Schleife. */
    }
}
