package a03innerclassdemo3;

public class Test {
    public static void main(String[] args) {
        Outer.Inner outer = new Outer().new Inner();
        outer.show();
    }
}
