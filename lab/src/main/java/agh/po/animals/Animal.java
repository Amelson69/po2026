package lab.src.main.java.agh.po.animals;


public abstract class Animal {

    protected String name;
    protected int legs;

    public Animal(String name, int legs) {
        this.name = name;
        this.legs = legs;
    }

    public abstract String getDescription();

    public abstract void makeSound();

    public int getLegs() {
        return legs;
    }

    public String getName() {
        return name;
    }
}
