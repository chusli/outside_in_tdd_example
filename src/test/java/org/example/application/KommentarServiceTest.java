package org.example.application;

import org.example.rest.Kommentar;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class KommentarServiceTest {
    @Test
    void readAndWriteKommentarInMemory() {
        KommentarService kommentarService = new KommentarService();
        kommentarService.save(new Kommentar("test kommentar"));

        List<Kommentar> kommentare = kommentarService.getAll();

        assertThat(kommentare).containsExactly(new Kommentar("test kommentar"));

    }
}