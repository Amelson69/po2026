package agh.po.symulator;

public class Samochod {
    private final Silnik silnik;
    private final SkrzyniaBiegow skrzynia;
    private final Sprzeglo sprzeglo;
    private Pozycja pozycja;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzeglo = sprzeglo;
        this.pozycja = pozycja;
    }

    public void wlacz() {
        silnik.uruchom();
    }

    public void wylacz() {
        silnik.zatrzymaj();
    }

    public double getVelocity() {
        double v = (this.silnik.obroty * 60 * 2)/(this.silnik.getAktualnePrzelozenie() * 1000);
        return v;
    }

    public Pozycja getPozycja() {
        return this.pozycja;
    }


}