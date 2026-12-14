package agh.po.symulator;

public class Silnik extends Komponent{
    int maxObroty = 5000;
    int minObroty = 800;
    int obroty;
    boolean wlaczony;
    SkrzyniaBiegow skrzynia;

    public Silnik(SkrzyniaBiegow skrzynia) {
        this.skrzynia = skrzynia;
    }

    void uruchom(){
        wlaczony = true;
        obroty = minObroty;
    };

    void zatrzymaj(){
        wlaczony = false;
        obroty = 0;
    };

    public void zwiekszObroty(){
        if(this.obroty+100<=this.maxObroty && this.wlaczony){
            this.obroty = this.obroty + 100;
        }
    }
    public void zmniejszObroty(){
        if(this.obroty-100>=this.minObroty && this.wlaczony){
            this.obroty = this.obroty - 100;
        }
    }


    public int getObroty(){return this.obroty;}


    public double getAktualnePrzelozenie() {
        return switch (this.skrzynia.aktualnyBieg) {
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