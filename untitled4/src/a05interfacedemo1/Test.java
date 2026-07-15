package a05interfacedemo1;

public class Test {
    public static void main(String[] args) {
        PingPangSporter ppps = new PingPangSporter("刘诗雯",23);
        System.out.println(ppps.getName()+","+ppps.getAge());
        ppps.study();
        ppps.speakEnglish();

    }
}
