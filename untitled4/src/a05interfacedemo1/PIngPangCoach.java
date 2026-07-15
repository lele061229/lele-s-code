package a05interfacedemo1;

public class PIngPangCoach extends Coach implements English{
    public PIngPangCoach() {
    }

    public PIngPangCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teach() {
        System.out.println("PingPangCoach teach PingPang");
    }

    @Override
    public void speakEnglish() {
        System.out.println("PingPangCoach speakEnglish");
    }
}
