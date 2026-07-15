package CircularLinkedSentinelList;

public class Test {
    public static void main(String[] args) {
        CircularLinkdeSentinelList list=new CircularLinkdeSentinelList();
        list.addFirst(3);
        list.addFirst(4);
        list.addFirst(5);
        list.addFirst(6);
        list.addFirst(7);
        list.addLast(2);
        list.removeByValue(6);
        list.removeFirst();
        for(Integer value:list){
            System.out.println(value);
        }
    }
}
