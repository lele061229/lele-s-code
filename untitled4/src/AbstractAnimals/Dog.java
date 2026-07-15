package AbstractAnimals;

public class Dog extends Animals implements swim{

    @Override
    public void swim() {
        System.out.println("Dog swim");
    }

    @Override
    public void eat() {
        System.out.println("Dog eat");
    }

    public Dog() {
    }

    public Dog(String name, int age) {
        super(name, age);
    }

}
