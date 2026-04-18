import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Deletelastnode{

    // Function to delete last node
    public static Node deleteLast(Node head) {

        // Case 1: Empty list
        if (head == null) {
            System.out.println("List is empty");
            return null;
        }

        // Case 2: Only one node
        if (head.next == null) {
            return null;
        }

        Node temp = head;

        // Traverse to second last node
        while (temp.next.next != null) {
            temp = temp.next;
        }

        // Delete last node
        temp.next = null;

        return head;
    }

    // Function to print list
    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        // Creating LinkedList: 10 → 20 → 30 → 40
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        // Delete last node
        head = deleteLast(head);

        // Print result
        printList(head);
    }
}