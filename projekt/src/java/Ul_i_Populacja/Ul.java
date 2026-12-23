package Ul_i_Populacja;

import java.util.*;

public class Ul {
    ArrayList<Pszczola> pszczoly = new ArrayList<>();
    ArrayList<Robotnica> robotnice = new ArrayList<>();
    ArrayList<Truten> trutnie = new ArrayList<>();
    ArrayList<Czerw> czerw = new ArrayList<>();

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
}