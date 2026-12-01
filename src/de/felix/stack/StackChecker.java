package de.felix.stack;

public class StackChecker {

    private void zeigeUeberschrift(String ueberschrift) {
        System.out.println("\n" + ueberschrift);
    }

    public static void main(String[] args) {
        StackChecker checker = new StackChecker();
        StackLoopsSolution uebung = new StackLoopsSolution();

        checker.zeigeUeberschrift("Anfangszustand:");
        uebung.pruefeLeerzustand();
        uebung.zeigeOberstesElement();

        checker.zeigeUeberschrift("Element auflegen und oberstes Element entfernen:");
        uebung.legeObenAuf(50);
        uebung.zeigeOberstesElement();
        uebung.entferneOberstesElement();
        uebung.zeigeOberstesElement();

        checker.zeigeUeberschrift("Stapel mit do-while leeren:");
        uebung.leereMitDoWhileSchleife();
        uebung.pruefeLeerzustand();

        checker.zeigeUeberschrift("Werte mit for auflegen und mit while entnehmen:");
        uebung.fuelleStapelMitForSchleife();
        uebung.leereMitWhileSchleife();
        uebung.pruefeLeerzustand();
    }
}
