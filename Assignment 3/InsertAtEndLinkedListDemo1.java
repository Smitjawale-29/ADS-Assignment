import java.util.*;

class Node{
	int data;
	Node next;
	
	Node(int data){
	this.data=data;
	this.next=null;
	}
}

public class InsertAtEndLinkedListDemo1{
	Node head;
	
	//insert at end
	void insertAtEnd(int value){
	Node newNode = new Node(value);
	
	//if list is empty
	if(head==null){
	head=newNode;
	return;
	}
	
	//traverse till last node
	Node temp = head;
	while(temp.next!=null){
	temp=temp.next;
	}
	
	//add  new node at end
	temp.next=newNode;
}
	//display Linkedlist
	void display(){
	Node temp = head;
	while(temp!=null){
	System.out.print(temp.data+ "->");
	temp=temp.next;
	}
	System.out.println("null");
	}


public static void main(String args[]){
	InsertAtEndLinkedListDemo1 list = new InsertAtEndLinkedListDemo1();
	
	//Existing LinkedList : [5, 10, 15]
	list.insertAtEnd(5);
	list.insertAtEnd(10);
	list.insertAtEnd(15);
	
	//insert new element: [20,25]
	list.insertAtEnd(20);
	list.insertAtEnd(25);
	
	//Display result
	System.out.println("LinkedList: ");
	list.display();
	
}
}