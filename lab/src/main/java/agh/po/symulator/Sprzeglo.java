package agh.po.symulator;

public class Sprzeglo extends Komponent{
    boolean stanSprzegla;

    void wcisnij(){
        stanSprzegla = true;
    };

    void zwolnij(){
        stanSprzegla = false;
    };

    boolean getstanSprzegla(){return  stanSprzegla;};
}
