import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class BeginningLinkedListDemo2{
    Node head;

    // Insert at beginning
    void insertAtBeginning(int value) {
        Node newNode = new Node(value);

        newNode.next = head; // link new node to current head
        head = newNode;      // make new node as head
    }

    // Display LinkedList
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        BeginningLinkedListDemo2 list = new BeginningLinkedListDemo2();

        // Existing LinkedList: [10, 20, 30]
        list.insertAtBeginning(30);
        list.insertAtBeginning(20);
        list.insertAtBeginning(10);

        // Insert new node at beginning: 5
        list.insertAtBeginning(5);

        // Display result
        System.out.print("LinkedList: ");
        list.display();
    }
}