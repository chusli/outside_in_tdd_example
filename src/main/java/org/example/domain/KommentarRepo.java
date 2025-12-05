package org.example.domain;

import org.example.rest.Kommentar;

import java.util.List;

public interface KommentarRepo {
    List<Kommentar> getAll();

    void save(Kommentar kommentar);
}
