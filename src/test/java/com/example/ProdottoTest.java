package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ProdottoTest {

    @Test
    public void primaPrezzo() {
        Prodotto p1 = new Prodotto(10, 15);
        assertEquals(147, p1.getPrezzo());
        Prodotto p2 = new Prodotto(100, 50);
        assertEquals(4750, p2.getPrezzo());
    }

    @Test
    public void dopoPrezzo() {
        Prodotto p1 = new Prodotto(10, 15);
        // Dopo il refactoring, sostituire il nome della nuova classe e confrontare i
        // risultati; i risultati dovrebbero essere gli stessi
        Prodotto p1r = new Prodotto(10, 15);
        assertEquals(p1.getPrezzo(), p1r.getPrezzo());
        Prodotto p2 = new Prodotto(100, 50);
        Prodotto p2r = new Prodotto(100, 50);
        assertEquals(p2.getPrezzo(), p2r.getPrezzo());
    }
}
