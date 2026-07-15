package AbstractAnimals;

public class Frog extends Animals implements swim{

    @Override
    public void eat() {
        System.out.println("吃虫子");
    }
    @Override
    public void swim(){
        System.out.println("青蛙在游泳");
    }

    public Frog() {
    }

    public Frog(String name,int age){
        super(name,age);
    }

}
