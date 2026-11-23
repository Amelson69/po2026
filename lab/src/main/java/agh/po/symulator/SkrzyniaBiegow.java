package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg;
    int iloscBiegow = 6;

    void zwiekszBieg(){
        if(aktualnyBieg<iloscBiegow){
            aktualnyBieg++;
        }
    };
    void zmniejszBieg(){
        if(aktualnyBieg>0){
            aktualnyBieg--;
        }
    }
}
