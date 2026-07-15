package SinglyLinkedList;

import java.util.Iterator;
import java.util.function.Consumer;

public class LinkedList implements Iterable<Integer> {
    private Node head=new Node(666,null);//哨兵节点
    Node p=head.next;
    @Override
    public Iterator<Integer> iterator() {
        final Node[] p = {head.next};
        return new Iterator<>() {
            @Override
            public boolean hasNext() {//是否有下一个元素
                return p[0] != null;
            }

            @Override
            public Integer next() {//返回当前元素的值，并且指向下一个元素
                int v = p[0].value;
                p[0] = p[0].next;
                return v;
            }
        };
    }

    private  static class Node{
        int value;
        Node next;

        public Node(int value,Node next){
            this.value=value;
            this.next=next;
        }
    }
    public void addFirst(int value){
         //1.链表为空

         //2.链表不为空
        head.next=new Node(value,head.next);
    }
    public void loop1(Consumer<Integer> consumer){
         Node p=head.next;
         while(p!=null){
            consumer.accept(p.value);
             p=p.next;
         }
    }
    public void loop2(Consumer<Integer> consumer){
        for(Node p=head.next;p!=null;p=p.next){
            consumer.accept(p.value);
        }
    }
    public void loop3(){//递归遍历
        recursion(head.next);
    }
    private void recursion(Node curr){//针对某个节点进行的操作
        if(curr==null){
            return;
        }
        System.out.println(curr.value);
        recursion(curr.next);

    }
    private Node findLast(){
        Node p;
        for(p=head;p.next!=null;p=p.next){}
        return p;
    }
    public void addLast(int value){
        Node last=findLast();
        last.next=new Node(value,null);
    }
    //构造一个节点
//    public void test(){
//        int i=0;
//        for(Node p=head;p!=null;p=p.next,i++){
//            System.out.println(p.value+"索引是:"+i);
//        }
//    }
    private Node findNode(int index){
        int i=0;
        for(Node p=head.next;p!=null;p=p.next,i++){
            System.out.println(p.value+"索引是:"+i);
            if(i==index){
                return p;
            }
        }
        return null;
    }
    public int get(int index){
        Node node=findNode(index);
        if(node==null){
            //抛出异常
            illefalIndex(index);
        }
        return node.value;
    }
    //向索引位置插入
    public void insert(int index,int value)
    {
        if(index==0){
            addFirst(value);
            return ;
        }
        Node prev=findNode(index-1);//找到上一个节点
        if(prev==null){
            //找不到
            illefalIndex(index);
        }
        prev.next=new Node(value,prev.next);

    }
    public void removeFirst(){
        if(head.next==null){
        }
        if (head.next != null) {
            head.next=head.next.next;
        }
    }
    private void illefalIndex(int index){
        throw new IllegalArgumentException(String.format(
                "index [%d]不合法%n",index));
    }
    public void remove(int index){
        Node prev=findNode(index-1);
        if(prev == null){
             illefalIndex(index);
        }
        Node removed=prev.next;
        if(removed==null){
            illefalIndex(index);
        }
        prev.next=prev.next.next;
    }


}
