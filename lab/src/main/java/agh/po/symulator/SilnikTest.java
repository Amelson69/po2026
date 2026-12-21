package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class SilnikTest {


    @Test
    public void nieUmrzyj() {
        Sprzeglo sprzeglo = new Sprzeglo();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(sprzeglo);
        Silnik silnik = new Silnik(skrzynia);

        silnik.uruchom();
        silnik.zwiekszObroty();
        assertEquals(900, silnik.getObroty());
    }

    @Test
    public void zwiekszObrotyNiePrzekraczaMax() {
        Sprzeglo sprzeglo = new Sprzeglo();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(sprzeglo);
        Silnik silnik = new Silnik(skrzynia);

        silnik.uruchom();
        assertThrows(IllegalStateException.class, () -> {
            for (int i = 0; i < 100; i++) {
                silnik.zwiekszObroty();
            }
        });
    }

    @Test
    public void zmniejszObrotyNiePrzekraczaMin() {
        Sprzeglo sprzeglo = new Sprzeglo();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(sprzeglo);
        Silnik silnik = new Silnik(skrzynia);

        silnik.uruchom();
        assertThrows(IllegalStateException.class, () -> {
            for (int i = 0; i < 100; i++) {
                silnik.zmniejszObroty();
            }
        });
    }

    @Test
    public void syf() {
        Sprzeglo sprzeglo1 = new Sprzeglo();
        SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow(sprzeglo1);
        Silnik silnik1 = new Silnik(skrzynia1);

        silnik1.uruchom();
        silnik1.zwiekszObroty();
        assertEquals(900, silnik1.getObroty());



        Sprzeglo sprzeglo2 = new Sprzeglo();
        SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow(sprzeglo2);
        Silnik silnik2 = new Silnik(skrzynia2);

        silnik2.uruchom();
        assertThrows(IllegalStateException.class, () -> {
            for (int i = 0; i < 100; i++) {
                silnik2.zwiekszObroty();
            }
        });



        Sprzeglo sprzeglo3 = new Sprzeglo();
        SkrzyniaBiegow skrzynia3 = new SkrzyniaBiegow(sprzeglo3);
        Silnik silnik3 = new Silnik(skrzynia3);

        silnik3.uruchom();
        assertThrows(IllegalStateException.class, () -> {
            for (int i = 0; i < 100; i++) {
                silnik3.zmniejszObroty();
            }
        });
    }
}