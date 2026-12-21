package agh.po.symulator;

public record Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, int waga, Pozycja pozycja,
                       String model, String rejestracja) {
    public Samochod(String model, String rejestracja, int waga, Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja) {
        this(silnik, skrzynia, sprzeglo, waga, pozycja, model, rejestracja);
    }

    public void wlacz() {
        if (this.sprzeglo.getStanSprzegla()) {
            silnik.uruchom();
        } else {
            throw new IllegalStateException("Nie można włączyć samochodu bez wciśniętego sprzęgła!");
        }
    }

    public void wylacz() {
        if (this.sprzeglo.getStanSprzegla()) {
            silnik.zatrzymaj();
        } else {
            throw new IllegalStateException("Nie można wyłączyć samochodu bez wciśniętego sprzęgła!");
        }
    }

    public double getVelocity() {
        if (this.skrzynia().getBieg() != 0 && this.silnik().wlaczony) {
            return (this.silnik.obroty * 60 * 2) / (this.silnik.getAktualnePrzelozenie() * 1000);
        } else return 0;
    }
}