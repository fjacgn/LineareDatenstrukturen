package de.felix;
/* "Die Klasse Queue
Objekte der Klasse Queue (Warteschlange) verwalten beliebige Objekte nach dem 
First-In-First-Out-Prinzip, d.h., das zuerst abgelegte Objekt wird als erstes wieder 
entnommen. " */

public class Queue {
    private Node head = null;
    private Node tail = null;
    /* "Konstruktor Queue(): Eine leere Schlange wird erzeugt." - nicht extra nötig */

    public boolean isEmpty()
  /* "boolean isEmpty() 
      Die Anfrage liefert den Wert true, wenn die Schlange keine Ob-
      jekte enthält, sonst liefert sie den Wert false." */ {
        return (head == null);
    }

    public void enqueue(Object pObject)
  /* "void enqueue(Object pObject) 
      Das Objekt pObject wird an die Schlange angehängt. Falls 
      pObject gleich null ist, bleibt die Schlange unverändert." */ {
        if (pObject != null) {
            Node neu = new Node(pObject, null);
            if (!isEmpty()) {
                tail.next = neu;
            } else {
                head = neu;  //!
            }
            tail = neu;
        }
    }

    public void dequeue()
   /* "void dequeue() 
       Das erste Objekt wird aus der Schlange entfernt. Falls die 
       Schlange leer ist, wird sie nicht verändert." */ {
        if (!isEmpty()) {
            head = head.next;
        } // nach Löschen des letzten Elements zeigt Schwanz irgendwo hin
        // -- aber egal, da isEmpty nur auf head==null abfragt
    }

    public Object front()
   /* "Object front() 
       Die Anfrage liefert das erste Objekt der Schlange. Die Schlange 
       bleibt unverändert. Falls die Schlange leer ist, wird null zurück 
       gegeben." */ {
        if (isEmpty()) {
            return (null);
        } else {
            return (head.content);
        }
    }
}