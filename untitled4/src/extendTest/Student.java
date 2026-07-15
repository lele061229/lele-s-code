package extendTest;

public class Student {
    String name;
    int age;
    int classyear;
    public void Student(){};
    public void Student(String name,int age,int classyear){
        this.name=name;
        this.age=age;
        this.classyear=classyear;

    }
    public void SetName(String name){
        this.name=name;
    }
    public String SetName(){
        return this.name;
    }
    public void SetAge(int age){
        this.age=age;
    }
    public int SetAge(){
        return this.age ;
    }
    public void SetClassyear(int classyear){
        this.classyear=classyear;
    }
    public int SetClassyear(){
        return this.classyear;
    }
    public void Eating(){
        System.out.println("Eating");
    }
    public void Study(){
        System.out.println("Study");
    }

}
