package Array;

public class MyLinkedList<T> {
    private class Node{
        T data;
        Node next;
        Node(T data){
            this.data=data;
        }
    }
    private Node head;
    private int size;
    public MyLinkedList(){
        head=null;
        size=0;
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size==0;
    }
    public void add(T element){
        Node newNode=new Node(element);
        if(head==null){
            head=newNode;
        }else{
            Node curr=head;
            while(curr.next!=null){
                curr=curr.next;
            }
            curr.next=newNode;
        }
        size++;
    }
    public void addFirst(T element) {
        Node newNode = new Node(element);
        newNode.next = head;
        head = newNode;
        size++;
    }
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
    public T get(int index){
        checkIndex(index);
        Node curr=head;
        for(int i=0;i<index;i++){
            curr=curr.next;
        }
        return curr.data;
    }
    public T remove(int index){
        checkIndex(index);
        T removed;
        if(index==0){
            removed=head.data;
            head=head.next;
        }else{
            Node prev=head;
            for(int i=0;i<index-1;i++){
                prev=prev.next;
            }
            removed=prev.next.data;
            prev.next=prev.next.next;
        }
        size--;
        return removed;

    }








}
