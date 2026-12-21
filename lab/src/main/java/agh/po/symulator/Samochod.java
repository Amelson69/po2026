package agh.po.symulator;

public class Samochod {
    private final Silnik silnik;
    private final SkrzyniaBiegow skrzynia;
    private final Sprzeglo sprzeglo;
    private int waga;
    private Pozycja pozycja;



    String model;
    String rejestracja;


    public Samochod(String model, String rejestracja, int waga, Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja) {
        this.waga=waga;
        this.model=model;
        this.rejestracja=rejestracja;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzeglo = sprzeglo;
        this.pozycja = pozycja;
    }

    public void wlacz() {
        if(this.sprzeglo.getStanSprzegla()) {
            silnik.uruchom();
        }
        else {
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

    public String getModel(){return this.model;}
    public String getRejestracja(){return this.rejestracja;}
    public int getWaga(){return this.waga;}
    public Silnik getSilnik(){return this.silnik;}
    public SkrzyniaBiegow getSkrzynia(){return this.skrzynia;}
    public Sprzeglo getSprzeglo() {return this.sprzeglo;}
}