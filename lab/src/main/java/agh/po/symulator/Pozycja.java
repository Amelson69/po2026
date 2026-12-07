package agh.po.symulator;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Pozycja {
    double x;
    double y;

    void aktualizujPozycję(double deltaX, double deltaY) {

    }

    String getPozycja() {
        return "Pozycja";
    }

    public void przemiesc(double dt, double v, Pozycja cel) {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;

        double krok = v*dt;
        double odleglosc = sqrt(pow(dx, 2) + pow(dy, 2));

        if (odleglosc>krok) {
            this.x = this.x + (krok * (cel.x / odleglosc)); // nawias daje cosinus kroku
            this.y = this.y + (krok * (cel.y / odleglosc));
        }
        else { //jeśli odległość jest równa 0, nie odbywa się żadne dzielenie, zakładamy krok >0 ZAWSZE
            this.x = cel.x;
            this.y = cel.y;
        }
    }
}
