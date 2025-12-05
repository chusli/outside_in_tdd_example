package org.example.rest;

import java.util.Iterator;
import java.util.List;

public class Kommentare implements Iterable<Kommentar> {

    private final List<Kommentar> kommentare;

    public Kommentare(List<Kommentar> kommentare) {
        this.kommentare = kommentare;
    }

    @Override
    public Iterator<Kommentar> iterator() {
        return kommentare.iterator();
    }
}
