package agh.po.symulator;

public class Main {
    public static void main(String[] args) {

        //Sprzęgło
        Sprzeglo sprzPunciak= new Sprzeglo();
        sprzPunciak.setNazwa("Szybkie Sprzęgło");
        sprzPunciak.setWaga(1);
        sprzPunciak.setCena(69);
        //Skrzynia Biegów
        SkrzyniaBiegow skrzPunciak = new SkrzyniaBiegow(sprzPunciak);
        skrzPunciak.setNazwa("Szybka Szkrynia Biegów");
        skrzPunciak.setWaga(2);
        skrzPunciak.setCena(69);
        //Silnik
        Silnik silPunciak = new Silnik(skrzPunciak);
        silPunciak.setNazwa("Szybki Silnik");
        silPunciak.setWaga(8);
        silPunciak.setCena(2137);
        //Pozycja
        Pozycja pozPunciak = new Pozycja();
        pozPunciak.setX(0);
        pozPunciak.setY(0);
        //Cel
        Pozycja cel = new Pozycja();
        cel.setX(4);
        cel.setY(3);
        
        
        


        Samochod punciak = new Samochod("Fiat", "KR1234", 99, silPunciak, skrzPunciak, sprzPunciak, pozPunciak);

        punciak.wlacz();
        while (!(punciak.pozycja().x== cel.x&& punciak.pozycja().y== cel.y)) {
            punciak.pozycja().przemiesc(0.1, 10, cel);
        }
    }
}
