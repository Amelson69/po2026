package agh.po.symulator;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Pozycja {
    double x;
    double y;

    void aktualizujPozycję(double deltaX, double deltaY, double deltaZ) {

    }

    String getPozycja() {
        return "Pozycja";
    }

    public void przenies(double dt, double v, Pozycja cel) {
        double odleglosc = sqrt(pow((cel.x), 2) + pow((cel.y), 2));
        this.x = this.x + dt*v*(cel.x / odleglosc);
        this.y = this.y + dt*v*(cel.y / odleglosc);
    }
}
