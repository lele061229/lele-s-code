package a02innerclassdemo2;

public class Outer {

    private class Inner{

    }
    public Inner getInner(){
        return new Inner();
    }
}
