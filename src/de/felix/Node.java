package de.felix;
// Teil des Projekts "ADT14" für Queue, Stack und List
// R. Krell, 15.1.2014 - für IF Q2M - www.r-krell.de

public class Node   // Knoten
{
    Object content;
    Node next;

    public Node(Object pObject, Node next)
    {
        content = pObject;
        this.next = next;
    }
}