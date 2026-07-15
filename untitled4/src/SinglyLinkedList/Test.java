package SinglyLinkedList;

import org.junit.jupiter.api.Assertions;

import java.util.List;

public class Test {

    public static void test1(){
        LinkedList list = new LinkedList();
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        list.addFirst(4);

        list.loop1(value-> System.out.println(value));
    }
    @org.junit.jupiter.api.Test
    public  void test2(){
        LinkedList list = new LinkedList();
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        list.addFirst(4);

        list.loop2(value->{System.out.println(value);});
    }
    @org.junit.jupiter.api.Test
    public void test3(){
        LinkedList list = new LinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        //Assertions.assertIterableEquals(List.of(1,2,3,4),list);//对比两个链表元素是否相同
        //list.test();
        int i=list.get(2);
        System.out.println(i);
    }



    public void test4(){
        LinkedList list = new LinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);//在此处插入新的节点
        list.addLast(4);
        list.insert(2,5);
        for(Integer value:list){
            System.out.println(value);
        }

    }


    public void test5(){
        LinkedList list = new LinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.removeFirst();
        for(Integer value:list){
            System.out.println(value);
        }
        System.out.println("---------------");
        list.removeFirst();
        for(Integer value:list){
            System.out.println(value);
        }
    }
    public void test6(){
        LinkedList list = new LinkedList();
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        list.addFirst(4);
        list.remove(2);
        list.loop3();
//        for(Integer value:list){
//            System.out.println(value);
//        }
    }
     void main(){
        test6();
    }




}
