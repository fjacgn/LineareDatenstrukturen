package de.felix.arrays;

public class ArrayChecker {

    // Konstruktor
    public ArrayChecker() {
    }

    private void printStringArray(String[] aStringArray) {
        for (int i = 0; i < aStringArray.length; i++) {
            System.out.println(aStringArray[i]);
        }
    }

    private void printIntArray(int[] anIntArray) {
        for (int i = 0; i < anIntArray.length; i++) {
            System.out.println(anIntArray[i]);
        }
    }

    public static void main(String[] args) {
        ArrayChecker checker = new ArrayChecker();
        ArrayLoopsSolution arrayLoops = new ArrayLoopsSolution();
        System.out.println("\nUnsortiertes Array Namen:");
        checker.printStringArray(arrayLoops.getNamen());
        arrayLoops.sortiereNamen();
        System.out.println("\nSortiertes Array Namen:");
        checker.printStringArray(arrayLoops.getNamen());
        System.out.println("\nArray Alter:");
        checker.printIntArray(arrayLoops.getAlter());
    }
}
