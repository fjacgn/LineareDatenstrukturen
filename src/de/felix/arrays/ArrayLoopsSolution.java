package de.felix.arrays;

public class ArrayLoopsSolution {

    private String[] namen = {"Ford", "Arthur", "Zaphod", "Spock"};

    private int[] alter = null;

    // Konstruktor
    public ArrayLoopsSolution() {
        initAlterArray();
    }

    // getter
    public String[] getNamen() {
        return namen;
    }

    public int[] getAlter() {
        return alter;
    }

    public void sortiereNamen() {
        /** Deine Aufgabe: Sortiere das Array namen alphabetisch. */
        for (int i = 0; i < namen.length - 1; i++) {
            for (int j = 0; j < namen.length - 1 - i; j++) {
                if (namen[j].compareTo(namen[j + 1]) > 0) {
                    String temp = namen[j];
                    namen[j] = namen[j + 1];
                    namen[j + 1] = temp;
                }
            }
        }
    }

    private void initAlterArray() {
        /** Deine Aufgabe: Initialisiere das Array alter mit der Laenge 4 und den Werten 42, 43, 44, 45. */
        alter = new int[4];
        alter[0] = 42;
        alter[1] = 43;
        alter[2] = 44;
        alter[3] = 45;
    }

}
