package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class SkrzyniaBiegowTest {

    @Test
    public void biegNieWychodziPozaZakres() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(sprzeglo);

        sprzeglo.wcisnij();

        // Próba wyjścia powyżej maksymalnego biegu (6)
        for (int i = 0; i < 15; i++) {
            skrzynia.zwiekszBieg();
        }
        assertEquals(6, skrzynia.aktualnyBieg);

        // Próba zejścia poniżej minimalnego biegu (0)
        for (int i = 0; i < 15; i++) {
            skrzynia.zmniejszBieg();
        }
        assertEquals(0, skrzynia.aktualnyBieg);
    }
}