package a06interfacedemo6;

public class InterImpl implements inter{

    @Override
    public void method() {
        System.out.println("重写method方法");

    }
    @Override
    public void show(){
        System.out.println("重写show方法");
    }
}
