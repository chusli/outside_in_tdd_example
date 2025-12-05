package org.example;

import org.example.domain.KommentarRepo;
import org.example.rest.Api;
import org.example.rest.Kommentar;
import org.example.rest.Kommentare;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AcceptanceTest {

    @Mock
    private KommentarRepo kommentarRepoMock;

    @InjectMocks
    private Api api;

    @Test
    void userCanPostAndReadComment() {
        when(kommentarRepoMock.getAll()).thenReturn(List.of(new Kommentar("mein kommentar")));
        api.post(new Kommentar("mein kommentar"));
        Kommentare kommentare = api.get();

        assertThat(kommentare).contains(new Kommentar("mein kommentar"));
    }
}