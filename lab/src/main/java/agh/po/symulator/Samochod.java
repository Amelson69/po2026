package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public record Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, int waga, Pozycja pozycja,
                       String model, String rejestracja) {

    private static final List<SamochodListener> listeners = new
            ArrayList<>();
    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l) { listeners.remove(l); }
    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }


    public Samochod(String model, String rejestracja, int waga, Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja) {
        this(silnik, skrzynia, sprzeglo, waga, pozycja, model, rejestracja);
    }

    public void wlacz() {
        if (this.sprzeglo.getStanSprzegla()) {
            silnik.uruchom();
            notifyListeners();
        } else {
            throw new IllegalStateException("Nie można włączyć samochodu bez wciśniętego sprzęgła!");
        }
    }

    public void wylacz() {
        if (this.sprzeglo.getStanSprzegla()) {
            silnik.zatrzymaj();
            notifyListeners();
        } else {
            throw new IllegalStateException("Nie można wyłączyć samochodu bez wciśniętego sprzęgła!");
        }
    }

    public void zwiekszBieg() throws Exception {
        this.skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        this.skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void dodajGazu() {
        this.silnik.zwiekszObroty();
        notifyListeners();
    }

    public void ujmijGazu() {
        this.silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        this.skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        this.skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }

    public double getVelocity() {
        if (this.skrzynia().getBieg() != 0 && this.silnik().wlaczony) {
            return (this.silnik.obroty * 60 * 2) / (this.silnik.getAktualnePrzelozenie() * 1000);
        } else return 0;
    }

    public Silnik getSilnik(){return this.silnik;}
    public SkrzyniaBiegow getSkrzynia(){return this.skrzynia;}
    public Sprzeglo getSprzeglo(){return this.sprzeglo;}
}