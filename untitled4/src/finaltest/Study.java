package finaltest;

public class Study {
    private String name;
    private int age;
    public Study(){};
    public Study(String name,int age){};
    public void setName(){
        this.name=name;
    }
    public void setAge(){
        this.age=age;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
}
