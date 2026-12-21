package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg;
    int iloscBiegow = 6;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(Sprzeglo sprzeglo) {
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0;
    }

    public void zwiekszBieg() {
        if (!this.sprzeglo.getStanSprzegla()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
        }
        else {
            throw new IllegalStateException("Nie można zwiększyć biegu powyżej maksymalnego!");
        }
    }
    public void zmniejszBieg() {
        if (!this.sprzeglo.getStanSprzegla()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
        }
        else{throw new IllegalStateException("Nie można zmniejszyć biegu poniżej minimalnego!");}
    }


    public int getBieg(){
        return aktualnyBieg;
    }

}
