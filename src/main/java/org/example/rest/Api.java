package org.example.rest;

import org.example.domain.KommentarRepo;

public class Api {

    private final KommentarRepo kommentarRepo;

    public Api(KommentarRepo kommentarRepo) {
        this.kommentarRepo = kommentarRepo;
    }

    public void post(Kommentar kommentar) {

    }

    public Kommentare get() {
        return new Kommentare(kommentarRepo.getAll());
    }
}
