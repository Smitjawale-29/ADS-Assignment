class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class DeleteFirstNode {

    // Function to delete first node
    public static Node deleteFirst(Node head) {
        if (head == null) {
            System.out.println("List is empty");
            return null;
        }

        // Move head to next node
        head = head.next;

        return head;
    }

    // Function to print list
    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " → ");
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

        // Delete first node
        head = deleteFirst(head);

        // Print result
        printList(head);
    }
}