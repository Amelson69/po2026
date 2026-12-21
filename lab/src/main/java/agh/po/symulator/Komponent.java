package agh.po.symulator;

public class Komponent {
    private String nazwa;
    private int cena;
    private int waga;

    public String getNazwa(){return this.nazwa;}
    public int getCena(){return this.cena;}
    public int getWaga(){return this.waga;}

    public void setNazwa(String n){nazwa=n;}
    public void setCena(int c){cena=c;}
    public void setWaga(int w){waga = w;}
}
