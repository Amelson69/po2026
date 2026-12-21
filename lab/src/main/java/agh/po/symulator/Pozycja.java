package agh.po.symulator;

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
        double odleglosc = Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));

        if (odleglosc>krok) {
            this.x = this.x + (krok * (dx / odleglosc)); // nawias daje cosinus kroku
            this.y = this.y + (krok * (dy / odleglosc));
        }
        else { //jeśli odległość jest równa 0, nie odbywa się żadne dzielenie, zakładamy krok >0 ZAWSZE
            this.x = cel.x;
            this.y = cel.y;
        }
    }

    public double getX() {return x;}
    public double getY() {return y;}

    public void setX(double pozX){x=pozX;}
    public void setY(double pozY){y=pozY;}
}
