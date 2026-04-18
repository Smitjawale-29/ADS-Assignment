import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Deletenodevalue{

    // Function to delete node by value
    public static Node deleteByValue(Node head, int value) {

        // Case 1: Empty list
        if (head == null) {
            System.out.println("List is empty");
            return null;
        }

        // Case 2: Value is at head
        if (head.data == value) {
            return head.next;
        }

        Node temp = head;

        // Traverse to find the node
        while (temp.next != null && temp.next.data != value) {
            temp = temp.next;
        }

        // If value found, delete node
        if (temp.next != null) {
            temp.next = temp.next.next;
        } else {
            System.out.println("Value not found");
        }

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

        // Delete node with value 30
        head = deleteByValue(head, 30);

        // Print result
        printList(head);
    }
}