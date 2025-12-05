package org.example.application;

import org.example.domain.KommentarRepo;
import org.example.rest.Kommentar;

import java.util.ArrayList;
import java.util.List;

public class KommentarService implements KommentarRepo {

    private final List<Kommentar> kommentare = new ArrayList<>();

    @Override
    public List<Kommentar> getAll() {
        return kommentare;
    }

    @Override
    public void save(Kommentar kommentar) {
        kommentare.add(kommentar);
    }
}
