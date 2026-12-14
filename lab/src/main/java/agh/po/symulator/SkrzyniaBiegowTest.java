package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class SkrzyniaBiegowTest {

    @Test
    public void bladZwiekszanie() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(sprzeglo);
        sprzeglo.zwolnij();
        assertThrows(IllegalStateException.class, skrzynia::zwiekszBieg);
    }
    @Test
    public void bladZmniejszanie() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(sprzeglo);
        sprzeglo.zwolnij();
        assertThrows(IllegalStateException.class, skrzynia::zmniejszBieg);
    }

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

    @Test
    public void syf() throws Exception {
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

        Sprzeglo sprzeglo2 = new Sprzeglo();
        SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow(sprzeglo2);
        sprzeglo2.zwolnij();
        assertThrows(IllegalStateException.class, skrzynia2::zwiekszBieg);

        Sprzeglo sprzeglo3 = new Sprzeglo();
        SkrzyniaBiegow skrzynia3 = new SkrzyniaBiegow(sprzeglo3);
        sprzeglo3.zwolnij();
        assertThrows(IllegalStateException.class, skrzynia3::zmniejszBieg);

    }
}