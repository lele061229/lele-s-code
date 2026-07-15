package CombineLinkedList;

import LeetCode83.DeleteSameListNode;

public class CombineLinkedList {

    private class ListNode{
        private int value;
        private ListNode next;
        public ListNode(){};
        public ListNode(int value, ListNode next){
            this.value = value;
            this.next = next;
        }
        private ListNode head=new ListNode(-1,null);//哨兵节点

    }
}
