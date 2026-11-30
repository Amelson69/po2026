package agh.po.symulator;

public class Silnik extends Komponent{
    int maxObroty;
    int obroty;
    boolean wlaczony;
    SkrzyniaBiegow skrzynia;

    public Silnik(SkrzyniaBiegow skrzynia) {
        this.skrzynia = skrzynia;
    }

    void uruchom(){
        wlaczony = true;
    };

    void zatrzymaj(){
        wlaczony = false;
    };

    void zwiekszObroty(){if(this.obroty+200<this.maxObroty){this.obroty = this.obroty + 200;}}
    void zmniejszObroty(){if(this.obroty-200>0){this.obroty = this.obroty - 200;}}

/*
    void ustalObroty() {
        if (wlaczony) {
            this.obroty = 1000;
        }
        else  {
            this.obroty = 0;
        }
    }
*/


    public double getAktualnePrzelozenie() {
        return switch (this.skrzynia.aktualnyBieg) {
            case -1 -> -0.008; // bieg wsteczny
            case 0  -> 0.0;    // luz
            case 1  -> 0.008;
            case 2  -> 0.014;
            case 3  -> 0.020;
            case 4  -> 0.026;
            case 5  -> 0.032;
            case 6  -> 0.038;
            default -> 0.0;    // obowiązkowe zabezpieczenie dla innych wartości
        };
    }
}