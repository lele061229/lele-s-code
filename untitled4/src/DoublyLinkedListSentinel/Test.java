package DoublyLinkedListSentinel;

public class Test {
    public static void main(String[] args) {
        DoublyLinkedListSentinel linkedList = new DoublyLinkedListSentinel();
        linkedList.addLast(1);
        linkedList.addLast(2);
        linkedList.addLast(3);
        linkedList.addLast(4);
        linkedList.addLast(5);
        linkedList.insert(3,7);
        linkedList.remove(3);
        for(Integer value:linkedList){
            System.out.println(value);
        }
    }
}
