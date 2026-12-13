package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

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
        for (int i = 0; i < 100; i++) {
            silnik.zwiekszObroty();
        }
        assertEquals(5000, silnik.getObroty());
    }

    @Test
    public void zwiekszObrotyNiePrzekraczaMin() {
        Sprzeglo sprzeglo = new Sprzeglo();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(sprzeglo);
        Silnik silnik = new Silnik(skrzynia);

        silnik.uruchom();
        for (int i = 0; i > 0; i--) {
            silnik.zmniejszObroty();
        }
        assertEquals(800, silnik.getObroty());
    }
}