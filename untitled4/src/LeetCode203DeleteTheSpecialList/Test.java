package LeetCode203DeleteTheSpecialList;

public class Test {
    public static void main(String[] args) {
        NodeList list=new NodeList();
        list.addFirst(4);
        list.addFirst(5);
        list.addFirst(6);
        list.addFirst(7);
        list.addFirst(8);
        list.delete(4);
        //list.insert(3,9);
        list.loop1();
    }
}
