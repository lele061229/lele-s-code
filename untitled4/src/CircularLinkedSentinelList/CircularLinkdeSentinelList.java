package CircularLinkedSentinelList;
import java.util.Iterator;

public class CircularLinkdeSentinelList implements Iterable<Integer> {

    @Override
    public Iterator<Integer> iterator() {
        final Node[] p = {sentinel.next};
        return new Iterator<Integer>() {
            @Override
            public boolean hasNext() {
                return p[0] !=sentinel;
            }

            @Override
            public Integer next() {
                int value = p[0].value;
                p[0] = p[0].next;
                return value;
            }
        };
    }



    private static class Node{
        Node prev;
        Node next;
        int value;
        public Node(Node prev, int value, Node next){
            this.prev=prev;
           this.value=value;
           this.next=next;
        }
    }
    private void illefalIndex(int index){
        throw new IllegalArgumentException(String.format(
                "index [%d]不合法%n",index));
    }
    private Node sentinel=new Node(null,0,null);
    public CircularLinkdeSentinelList(){
        sentinel.prev=sentinel;
        sentinel.next=sentinel;
    }
    public void addFirst(int value){
        Node a=sentinel;
        Node b=sentinel.next;
        Node added = new Node(a, value, b);
        a.next=added;
        b.prev=added;
    }
    public void addLast(int value){
        Node b=sentinel;
        Node a=sentinel.prev;
        Node added = new Node(a,value,b);
        b.prev=added;
        a.next=added;
    }
    public void removeFirst(){
        Node remove = sentinel.next;
        if(remove==sentinel){
            illefalIndex(0);
        }
        Node a=sentinel;
        Node b=remove.next;
        a.next=b;
        b.prev=a;
    }
    public void removeLast(){
        Node removed = sentinel.prev;
        Node a=removed.prev;
        Node b=sentinel;
        a.next=b;
        b.prev=a;
    }
    public void removeByValue(int value){
        Node removed=findByValue(value);
        if(removed==null){
            illefalIndex(0);
        }
        Node a = removed.prev;
        Node b = removed.next;
        a.next=b;
        b.prev=a;

    }
    private Node findByValue(int value){
        Node p=sentinel.next;
        while(p!=sentinel){
            if(p.value==value){
                return p;
            }
            p=p.next;
        }
        return null;
    }













}
