package de.felix.list;

import de.felix.List;

public class ListChecker {

    private void zeigeUeberschrift(String ueberschrift) {
        System.out.println("\n" + ueberschrift);
    }

    public static void main(String[] args) {
        ListChecker checker = new ListChecker();
        ListLoopsSolution uebung = new ListLoopsSolution();

        checker.zeigeUeberschrift("Urspruengliche Liste:");
        uebung.zeigeNamen();
        uebung.zeigeAnzahl();
        uebung.sucheName("Arthur");
        uebung.sucheName("Trillian");

        checker.zeigeUeberschrift("Namen ersetzen und einfuegen:");
        uebung.ersetzeErstenNamen("Ford", "Marvin");
        uebung.fuegeVorErstenNamenEin("Trillian");
        uebung.zeigeNamen();

        checker.zeigeUeberschrift("Namen entfernen:");
        uebung.entferneNamen("Zaphod");
        uebung.zeigeNamen();

        checker.zeigeUeberschrift("Listen verketten:");
        List weitereNamen = new List();
        weitereNamen.append("Eddie");
        weitereNamen.append("Deep Thought");
        uebung.haengeWeitereNamenAn(weitereNamen);
        uebung.zeigeNamen();
        System.out.println("Zusatzliste nach concat leer: " + weitereNamen.isEmpty());
        uebung.zeigeLetztenNamen();
    }
}
