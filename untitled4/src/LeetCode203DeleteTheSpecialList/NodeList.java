package LeetCode203DeleteTheSpecialList;

public class NodeList {
    private class Node{
        int value;
        Node next;

       public Node(int value,Node next){
            this.value=value;
            this.next=next;
       }
    }
    private Node head=new Node(666,null);
    public void addFirst(int value){
        Node node=new Node(value,head.next);
        head.next=node;
    }
    public Node getNode(int index){
        int i=0;
        for(Node p = head.next;p!=null;p=p.next,i++){
            if(i==index){
                return p;
            }
        }
        return null;
    }
    public void insert(int index,int value){
        Node prev=getNode(index-1);
        if(index == 0){
            addFirst(value);
            return;
        }
        prev.next=new Node(value,prev.next);
    }

    public void delete(int value){
        if(head.next==null){
            return;
        }
        Node current=head;
        while(current.next!=head){
            if(current.next.value == value){
                current.next=current.next.next;
                return ;
            }
            current=current.next;
        }
    }
    public void loop1(){
        for(Node p=head.next;p!=null;p=p.next){
            System.out.println(p.value);
        }
    }



}
