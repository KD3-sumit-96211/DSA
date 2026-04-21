package com.sunbeam.test;

public class Assign23 {
	class Node {
	    int data;
	    Node next;

	    public Node(int data) {
	        this.data = data;
	        this.next = null;
	    }
	}

	class SortedLinkedList {
	    Node head;

	    // Insert in sorted order (ascending)
	    public void insertSorted(int value) {
	        Node newNode = new Node(value);

	        // Case 1: Empty list OR insert at beginning
	        if (head == null || value < head.data) {
	            newNode.next = head;
	            head = newNode;
	            return;
	        }

	        // Case 2: Insert in middle or end
	        Node temp = head;

	        while (temp.next != null && temp.next.data < value) {
	            temp = temp.next;
	        }

	        newNode.next = temp.next;
	        temp.next = newNode;
	    }

	    // Display list
	    public void display() {
	        Node temp = head;
	        while (temp != null) {
	            System.out.print(temp.data + " -> ");
	            temp = temp.next;
	        }
	        System.out.println("null");
	    }
	}

	public class Main {
	    public static void main(String[] args) {
	        SortedLinkedList list = new SortedLinkedList();

	        list.insertSorted(30);
	        list.insertSorted(10);
	        list.insertSorted(20);
	        list.insertSorted(25);

	        list.display();
	    }
	}

}
