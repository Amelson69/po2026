package lab.src.main.java.agh.po.animals;


public class Dog extends Animal {

    public Dog(String name) {
        super(name, 4);
    }

    @Override
    public String getDescription() {
        return "Pies o imieniu " + name +
                ", liczba nog: " + legs;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " szczeka: Hau hau!");
    }
}
