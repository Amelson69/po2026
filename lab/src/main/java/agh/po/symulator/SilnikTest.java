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
        for (int i = 0; i < 100; i++) {
            silnik2.zwiekszObroty();
        }
        assertEquals(5000, silnik2.getObroty());




        Sprzeglo sprzeglo3 = new Sprzeglo();
        SkrzyniaBiegow skrzynia3 = new SkrzyniaBiegow(sprzeglo3);
        Silnik silnik3 = new Silnik(skrzynia3);

        silnik3.uruchom();
        for (int i = 0; i > 0; i--) {
            silnik3.zmniejszObroty();
        }
        assertEquals(800, silnik3.getObroty());
    }
}