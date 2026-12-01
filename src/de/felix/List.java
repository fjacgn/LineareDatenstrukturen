package de.felix;

import java.util.ArrayList;

public class List
{
    private ArrayList<Object> liste;
    private int act;

    public List()
    {
        liste = new ArrayList<Object>();
        act = -1;
    }

    /**
     * Liefert true, wenn die Liste leer ist,
     * andernfalls false.
     */
    public boolean isEmpty()
    {
        return liste.isEmpty();
    }

    /**
     * Liefert true, wenn es ein aktuelles
     * Objekt gibt, andernfalls false.
     */
    public boolean hasAccess()
    {
        return act >= 0;
    }

    /**
     * Das nächste Objekt wird zum aktuellen Objekt.
     * Falls kein Nachfolger vorhanden ist oder
     * es kein aktuelles Objekt gibt, gibt es
     * anschließend kein aktuelles Objekt mehr.
     */
    public void next()
    {
        if (hasAccess() && act < liste.size() - 1)
            act++;
        else
            act = -1;
    }

    /**
     * Das erste Objekt wird zum aktuellen Objekt.
     * Ist die Liste leer, geschieht nichts.
     */
    public void toFirst()
    {
        if (!isEmpty())
            act = 0;
    }

    /**
     * Das letzte Objekt wird zum aktuellen Objekt.
     * Ist die Liste leer, geschieht nichts.
     */
    public void toLast()
    {
        if (!isEmpty())
            act = liste.size() - 1;
    }

    /**
     * Liefert das aktuelle Objekt oder null,
     * falls kein aktuelles Objekt existiert.
     */
    public Object getContent()
    {
        if (hasAccess())
            return liste.get(act);
        else
            return null;
    }

    /**
     * Ersetzt das aktuelle Objekt durch x.
     * Falls kein aktuelles Objekt existiert
     * oder x gleich null ist, geschieht nichts.
     */
    public void setContent(Object x)
    {
        if (hasAccess() && x != null)
            liste.set(act, x);
    }

    /**
     * Hängt x an das Ende der Liste an.
     * Das aktuelle Objekt bleibt unverändert.
     * Bei leerer Liste gibt es anschließend
     * weiterhin kein aktuelles Objekt.
     * null wird nicht eingefügt.
     */
    public void append(Object x)
    {
        if (x != null)
            liste.add(x);
    }

    /**
     * Fügt x vor dem aktuellen Objekt ein.
     * Das bisherige aktuelle Objekt bleibt aktuell.
     *
     * Ist die Liste leer, wird x eingefügt,
     * ohne dass es ein aktuelles Objekt gibt.
     *
     * Ist die Liste nicht leer und gibt es
     * kein aktuelles Objekt, geschieht nichts.
     *
     * null wird nicht eingefügt.
     */
    public void insert(Object x)
    {
        if (x == null)
            return;

        if (isEmpty())
        {
            liste.add(x);
            return;
        }

        if (hasAccess())
        {
            liste.add(act, x);
            act++;
        }
    }

    /**
     * Hängt alle Elemente von pList an diese
     * Liste an. Anschließend ist pList leer.
     * Das aktuelle Objekt bleibt unverändert.
     *
     * Falls pList null oder leer ist,
     * geschieht nichts.
     */
    public void concat(List pList)
    {
        if (pList == null || pList == this)
            return;

        if (pList.isEmpty())
            return;

        liste.addAll(pList.liste);
        pList.liste.clear();
        pList.act = -1;
    }

    /**
     * Entfernt das aktuelle Objekt.
     * Der Nachfolger wird zum aktuellen Objekt.
     * Wird das letzte Objekt entfernt, gibt es
     * anschließend kein aktuelles Objekt mehr.
     *
     * Ohne aktuelles Objekt geschieht nichts.
     */
    public void remove()
    {
        if (!hasAccess())
            return;

        liste.remove(act);

        if (act == liste.size())
            act = -1;
    }
}