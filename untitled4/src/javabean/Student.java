package javabean;

public class Student {
    public String name;
    public int age;
    public Student(){};
    public Student(String name,int age){
        this.name=name;
        this.age=age;
    }public void setName(String name){
        this.name=name;
    }
    public String getName(String name){
        return name;
    }

    public void Study(){
        System.out.println("He is study");
    }

}
