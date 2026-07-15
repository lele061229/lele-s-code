package a08interfacedemo8;

public interface Inter {
    public default void show1(){
        System.out.println("show1方法开始执行");
        //System.out.println("记录程序方法执行的细节");
        show3();
    };
    public default void show2(){
        System.out.println("show2方法开始执行");
        //System.out.println("记录程序方法执行的细节");
        show3();
    }
    private  void show3(){
        System.out.println("记录程序方法执行的细节");
    }
    //静态的私有方法static是给静态的方法用的


}
