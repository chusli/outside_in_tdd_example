package org.example;

import org.junit.jupiter.api.Test;

class AcceptanceTest {
    @Test
    void userCanPostAndReadComment() {
        Api api = new Api();

        api.post(new Kommentar("mein kommentar"));
        Kommentare kommentare = api.get();

        assertThat(kommentare).contains(new Kommentar("mein kommentar"));
    }
}