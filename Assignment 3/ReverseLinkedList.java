import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class ReverseLinkedList{

    // Function to reverse LinkedList
    public static Node reverseList(Node head) {
        Node prev = null;
        Node current = head;
        Node next = null;

        while (current != null) {
            next = current.next;   // store next
            current.next = prev;   // reverse link
            prev = current;        // move prev
            current = next;        // move current
        }

        return prev; // new head
    }

    // Function to print list
    public static void printList(Node head) {
        if (head == null) {
            System.out.println("LinkedList: (empty)");
            return;
        }

        Node temp = head;
        System.out.print("LinkedList: ");
        while (temp != null) {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        // Case 1: 10 → 20 → 30 → 40
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        head = reverseList(head);
        printList(head);

        // Case 2: Empty list
        Node emptyHead = null;
        emptyHead = reverseList(emptyHead);
        printList(emptyHead);
    }
}