package extendTest;

public class Teacher extends Student{
    String Subject;
    public void Subject(String Subject){
        this.Subject=Subject;
    }
    public String Subject(){
        return this.Subject;
    }
    public void Teaching(){
        System.out.println("Teaching");
    }

}
