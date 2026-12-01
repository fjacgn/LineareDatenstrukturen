package de.felix.list;

import de.felix.List;

public class ListLoopsSolution {

    private List namen;

    public ListLoopsSolution() {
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
        if (namen.isEmpty()) {
            System.out.println("(Liste ist leer)");
            return;
        }

        namen.toFirst();
        do {
            System.out.println(namen.getContent());
            namen.next();
        } while (namen.hasAccess());
    }

    public void zeigeAnzahl() {
        int anzahl = 0;
        namen.toFirst();
        while (namen.hasAccess()) {
            anzahl++;
            namen.next();
        }
        System.out.println("Anzahl: " + anzahl);
    }

    public void sucheName(String gesuchterName) {
        boolean gefunden = false;
        namen.toFirst();
        while (namen.hasAccess() && !gefunden) {
            if (gesuchterName != null && gesuchterName.equals(namen.getContent())) {
                gefunden = true;
            } else {
                namen.next();
            }
        }
        System.out.println(gesuchterName + (gefunden ? " ist enthalten." : " ist nicht enthalten."));
    }

    public void ersetzeErstenNamen(String alterName, String neuerName) {
        if (alterName == null || neuerName == null) {
            return;
        }

        namen.toFirst();
        while (namen.hasAccess()) {
            if (alterName.equals(namen.getContent())) {
                namen.setContent(neuerName);
                return;
            }
            namen.next();
        }
    }

    public void entferneNamen(String zuEntfernenderName) {
        if (zuEntfernenderName == null) {
            return;
        }

        namen.toFirst();
        while (namen.hasAccess()) {
            if (zuEntfernenderName.equals(namen.getContent())) {
                namen.remove();
            } else {
                namen.next();
            }
        }
    }

    public void fuegeVorErstenNamenEin(String neuerName) {
        namen.toFirst();
        namen.insert(neuerName);
    }

    public void haengeWeitereNamenAn(List weitereNamen) {
        namen.concat(weitereNamen);
    }

    public void zeigeLetztenNamen() {
        namen.toLast();
        if (namen.hasAccess()) {
            System.out.println("Letzter Name: " + namen.getContent());
        } else {
            System.out.println("Die Liste ist leer.");
        }
    }
}
