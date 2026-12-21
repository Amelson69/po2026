package agh.po.symulator;

public class Samochod {
    private final Silnik silnik;
    private final SkrzyniaBiegow skrzynia;
    private final Sprzeglo sprzeglo;
    private final int waga;
    private final Pozycja pozycja;

    private final String model;
    private final String rejestracja;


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
        else {throw new IllegalStateException("Nie można włączyć samochodu bez wciśniętego sprzęgła!");}
    }

    public void wylacz() {
        if(this.sprzeglo.getStanSprzegla()) {
            silnik.zatrzymaj();
        }
        else {throw new IllegalStateException("Nie można wyłączyć samochodu bez wciśniętego sprzęgła!");}
    }

    public double getVelocity() {
        if (this.getSkrzynia().getBieg() !=0 && this.getSilnik().wlaczony) {
            return (this.silnik.obroty * 60 * 2) / (this.silnik.getAktualnePrzelozenie() * 1000);
        }
        else return 0;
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