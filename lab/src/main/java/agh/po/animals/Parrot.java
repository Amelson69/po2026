package lab.src.main.java.agh.po.animals;


public class Parrot extends Animal {

    public Parrot(String name) {
        super(name, 2);
    }

    @Override
    public String getDescription() {
        return "Papuga o imieniu " + name +
                ", liczba nog: " + legs;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " mowi: Kra kra!");
    }
}
