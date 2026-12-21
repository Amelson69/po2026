package agh.po.symulator;

public class Sprzeglo extends Komponent{
    private boolean stanSprzegla;

    public void wcisnij(){
        this.stanSprzegla = true;
    };

    public void zwolnij(){
        this.stanSprzegla = false;
    };

    public boolean getStanSprzegla(){return  stanSprzegla;}

    public String getStanSprzeglatxt(){
        if (stanSprzegla){return "wciśnięte";}
        else{return "puszczone";}
    }

}
