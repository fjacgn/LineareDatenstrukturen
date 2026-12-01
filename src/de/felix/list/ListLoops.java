package de.felix.list;

import de.felix.List;

public class ListLoops {

    private List namen;

    public ListLoops() {
        namen = new List();
        namen.append("Ford");
        namen.append("Arthur");
        namen.append("Zaphod");
        namen.append("Spock");
    }

    public List getNamen() {
        return namen;
    }

    public void zeigeNamen() {
        /** Deine Aufgabe: Gib alle Namen mit einer Schleife aus. */
    }

    public void zeigeAnzahl() {
        /** Deine Aufgabe: Zaehle die Namen und gib die Anzahl aus. */
    }

    public void sucheName(String gesuchterName) {
        /** Deine Aufgabe: Pruefe mit einer Schleife, ob der Name in der Liste steht. */
    }

    public void ersetzeErstenNamen(String alterName, String neuerName) {
        /** Deine Aufgabe: Ersetze das erste Vorkommen von alterName durch neuerName. */
    }

    public void entferneNamen(String zuEntfernenderName) {
        /** Deine Aufgabe: Entferne alle Vorkommen des Namens aus der Liste. */
    }

    public void fuegeVorErstenNamenEin(String neuerName) {
        /** Deine Aufgabe: Fuege neuerName vor dem ersten Listenelement ein. */
    }

    public void haengeWeitereNamenAn(List weitereNamen) {
        /** Deine Aufgabe: Haenge alle Elemente von weitereNamen an namen an. */
    }

    public void zeigeLetztenNamen() {
        /** Deine Aufgabe: Mache das letzte Element aktuell und gib es aus. */
    }
}
