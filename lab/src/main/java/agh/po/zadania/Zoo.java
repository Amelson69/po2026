package lab.src.main.java.agh.po.zadania;

import lab.src.main.java.agh.po.animals.Animal;
import lab.src.main.java.agh.po.animals.Dog;
import lab.src.main.java.agh.po.animals.Parrot;
import lab.src.main.java.agh.po.animals.Snake;

import java.util.Random;

public class Zoo {

    public static void main(String[] args) {

        Animal[] animals = new Animal[100];

        Random random = new Random();

        String[] names = {
                "Max", "Lola", "Reksio", "Koko",
                "Azor", "Fifi", "Stefan", "Puszek"
        };

        // Losowe wypelnianie tablicy zwierzetami
        for (int i = 0; i < animals.length; i++) {

            int type = random.nextInt(3);

            String name = names[random.nextInt(names.length)];

            switch (type) {

                case 0:
                    animals[i] = new Parrot(name);
                    break;

                case 1:
                    animals[i] = new Dog(name);
                    break;

                case 2:
                    animals[i] = new Snake(name);
                    break;
            }
        }

        // Wyswietlanie zwierzat
        System.out.println("ZWIERZETA W ZOO:");

        for (Animal animal : animals) {
            System.out.println(animal.getDescription());
        }

        // Obliczanie sumy nog
        int totalLegs = 0;

        for (Animal animal : animals) {
            totalLegs += animal.getLegs();
        }

        System.out.println("\nLaczna liczba nog: " + totalLegs);

        // Wydawanie dzwiekow przez zwierzeta
        System.out.println("\nODGLOSY ZWIERZAT:");

        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}
