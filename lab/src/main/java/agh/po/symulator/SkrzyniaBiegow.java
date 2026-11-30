package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg;
    int iloscBiegow = 6;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(Sprzeglo sprzeglo) {
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0;
    }

    public void zwiekszBieg(){
        if (this.sprzeglo.getstanSprzegla()) {
            if (aktualnyBieg < iloscBiegow) {
                aktualnyBieg++;
            }
        else{ throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła!");}
        }
    };
    public void zmniejszBieg(){
        if(aktualnyBieg>-1){
            aktualnyBieg--;
        }
    }

    public int getBieg(){
        return aktualnyBieg;
    }
}
