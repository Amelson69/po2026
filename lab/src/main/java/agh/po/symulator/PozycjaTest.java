package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class PozycjaTest {

    @Test
    public void przemiescKrokPosredni() {
        Pozycja start = new Pozycja();
        start.x = 0.0;
        start.y = 0.0;

        Pozycja cel1 = new Pozycja();
        cel1.x = 3.0;
        cel1.y = 4.0; // odległość = 5.0

        // Prędkość 10, dt = 0.2 -> krok = 2.0 (2/5 trasy: x = 1.2, y = 1.6)
        start.przemiesc(0.2, 10.0, cel1);
        assertEquals(1.2, start.x, 0.0001);
        assertEquals(1.6, start.y, 0.0001);
    }

    @Test
    public void przemiescZatrzymujeSieWCelu() {
        Pozycja start = new Pozycja();
        start.x = 1.0;
        start.y = 1.0;

        Pozycja cel = new Pozycja();
        cel.x = 4.0;
        cel.y = 5.0; // odległość = 5.0

        // Dokładnie 5.0 jednostki kroku -> trafia idealnie w cel
        start.przemiesc(0.5, 10.0, cel);

        assertEquals(4.0, start.x, 0.0001);
        assertEquals(5.0, start.y, 0.0001);
    }

    @Test
    public void przemiescNiePrzeskakujeCelu() {
        Pozycja start = new Pozycja();
        start.x = 0.0;
        start.y = 0.0;

        Pozycja cel = new Pozycja();
        cel.x = 3.0;
        cel.y = 4.0; // odległość = 5.0

        // Krok = 50.0 (znacznie większy niż odległość 5.0) -> nie powinien przestrzelić
        start.przemiesc(5.0, 10.0, cel);

        assertEquals(3.0, start.x, 0.0001);
        assertEquals(4.0, start.y, 0.0001);
    }




}