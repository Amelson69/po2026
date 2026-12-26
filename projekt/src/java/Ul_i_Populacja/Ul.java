package Ul_i_Populacja;

import Srodowisko_i_Zarzadzanie.Obserwator;
import java.util.*;

public class Ul implements Obserwator{
    ArrayList<Pszczola> pszczoly = new ArrayList<>();
    ArrayList<Robotnica> robotnice = new ArrayList<>();
    ArrayList<Truten> trutnie = new ArrayList<>();
    ArrayList<Czerw> czerwie = new ArrayList<>(); //niepoprawne gramatycznie ale dla rozróżnienia XD

    float halas;
    float pojemnoscMiodu;
    int pojemnoscPszczol;
    int zapasMiodu;
    float nastrojRojenia;


//     void main() {
//        Robotnica maja = new Robotnica();
//        maja.imie = "Maja";
//
//        robotnice.add(maja);
//
//        }

    public void czystka() {
        // removeIf samo przeleci przez całą listę i wywali martwe pszczoły
        pszczoly.removeIf(p -> !p.getZyje());
    }

    public void ekipa(){
        for (Robotnica robotnica : robotnice) {System.out.println(robotnica.imie);}
    }

    @Override
    public void minelaGodzina() {

    }
}