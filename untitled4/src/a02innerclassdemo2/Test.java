package a02innerclassdemo2;

public class Test {
    public static void main(String[] args) {
        //Outer.Inner oi=new Outer().new Inner();
        Outer o=new Outer();
        o.getInner();
        Object obj=o.getInner();
        System.out.println(obj);
        System.out.println(o.getInner());
    }
}
