package com.datastructurealgorithms.linkedlist;

public class SinglyLinkedList {
    private ListNode head;

    private static class ListNode {
        private int data;
        private ListNode next;

        public ListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void displaySinglyLinkedList() {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedList singlyLinkedListObj = new SinglyLinkedList();
        singlyLinkedListObj.head = new ListNode(10);
        ListNode listNodeTwo = new ListNode(20);
        ListNode listNodeThree = new ListNode(30);
        ListNode listNodeFour = new ListNode(40);

        singlyLinkedListObj.head.next = listNodeTwo;
        listNodeTwo.next = listNodeThree;
        listNodeThree.next = listNodeFour;

        singlyLinkedListObj.displaySinglyLinkedList();
    }
}
