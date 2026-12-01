package de.felix.queue;

public class QueueChecker {

    private void zeigeUeberschrift(String ueberschrift) {
        System.out.println("\n" + ueberschrift);
    }

    public static void main(String[] args) {
        QueueChecker checker = new QueueChecker();
        QueueLoopsSolution uebung = new QueueLoopsSolution();

        checker.zeigeUeberschrift("Anfangszustand:");
        uebung.pruefeLeerzustand();
        uebung.zeigeVorderstesElement();

        checker.zeigeUeberschrift("Element einfuegen und vorderstes Element entfernen:");
        uebung.fuegeElementEin("Trillian");
        uebung.entferneVorderstesElement();
        uebung.zeigeVorderstesElement();

        checker.zeigeUeberschrift("Warteschlange FIFO verarbeiten:");
        uebung.verarbeiteWarteschlange();
        uebung.pruefeLeerzustand();
        uebung.zeigeVorderstesElement();
    }
}
