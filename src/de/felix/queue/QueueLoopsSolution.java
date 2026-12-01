package de.felix.queue;

import de.felix.Queue;

public class QueueLoopsSolution {

    private Queue warteschlange;

    public QueueLoopsSolution() {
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
        System.out.println(warteschlange.isEmpty()
                ? "Die Warteschlange ist leer."
                : "Die Warteschlange ist nicht leer.");
    }

    public void zeigeVorderstesElement() {
        if (warteschlange.isEmpty()) {
            System.out.println("Die Warteschlange ist leer.");
        } else {
            System.out.println("Vorderstes Element: " + warteschlange.front());
        }
    }

    public void fuegeElementEin(String element) {
        warteschlange.enqueue(element);
    }

    public void entferneVorderstesElement() {
        if (warteschlange.isEmpty()) {
            System.out.println("Die Warteschlange ist leer.");
        } else {
            System.out.println("Entfernt: " + warteschlange.front());
            warteschlange.dequeue();
        }
    }

    public void verarbeiteWarteschlange() {
        while (!warteschlange.isEmpty()) {
            System.out.println("Verarbeitet: " + warteschlange.front());
            warteschlange.dequeue();
        }
    }
}
