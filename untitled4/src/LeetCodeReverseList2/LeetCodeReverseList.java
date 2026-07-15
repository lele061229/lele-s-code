package LeetCodeReverseList2;

import java.util.Iterator;

public class LeetCodeReverseList {
    public static class ListNode implements Iterable<Integer> {
        public static class Node {
            int value;
            Node next;

            public Node(int value, Node next) {
                this.value = value;
                this.next = next;
            }
        }

        private Node head = new Node(666, null);


        @Override
        public Iterator<Integer> iterator() {
            final Node[] p = {head.next};
            return new Iterator<>() {
                @Override
                public boolean hasNext() {
                    return p[0] != null;
                }

                @Override
                public Integer next() {
                    int v = p[0].value;
                    p[0] = p[0].next;
                    return v;
                }
            };
        }

        public void addFirst(int value) {
            Node add = new Node(value, head.next);
            head.next = add;
        }

        public Node findNode(int index) {
            int i = 0;
            for (Node p = head.next; p != null; p = p.next, i++) {
                if (i == index) {
                    //System.out.println(i);
                    return p;
                }
            }
            return null;
        }

        public void insert(int index, int value) {
            Node prev = findNode(index - 1);
            prev.next = new Node(value, prev.next);
        }

        public void loop1() {
            int count=0;
            for (Node p = head.next; p != null; p = p.next) {
                count++;
            }
            int[] arr = new int[count];
            int index=0;
            for (Node p = head.next; p != null; p = p.next) {
                arr[index]=p.value;
                System.out.print(arr[index]);
                index++;
            }
        }

//        public void reverse() {
//            for (Node p = head.next; p != null; p = p.next, count++) {
//                arr[count] = p.value;
//                while (count >= 0) {
//                    System.out.println(arr[count]);
//                    count--;
//                }
//            }
//
//
//        }
        public void reverse() {
            // 先把链表元素存入数组
            int count=0;
            for(Node p = head.next; p != null; p = p.next){
                count++;
            }
            int[] arr=new int[count];
            int index=0;
            for (Node p = head.next; p != null; p = p.next) {
                arr[index++] = p.value;
            }

            // 从数组末尾向前打印，实现反转效果
            for (int i = count - 1; i >=0; i--) {
                System.out.print(arr[i]);
            }
            System.out.print("\n");
        }



      public Node reverseList(Node head){
            Node n1=null;
            Node p=head;
            while(p!=null){
                n1=new Node(p.value,n1);
                p=p.next;
            }
            return n1;

      }

    }
}
