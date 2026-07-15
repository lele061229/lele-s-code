package a09innerfacedemo9;

public class Test {
    public static void main(String[] args) {
        new Swim(){//匿名内部类
            @Override
            public void swim() {
                System.out.println("重写Swim方法");
            }
        };
    }
}
