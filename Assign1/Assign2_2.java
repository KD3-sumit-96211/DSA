package com.sunbeam.test;

public class Assign2_2 {
	class Node {
	    int data;
	    Node next;

	    public Node(int data) {
	        this.data = data;
	        this.next = null;
	    }
	}

	class SinglyLinkedList {
	    Node head;

	    // Add at end (helper method)
	    public void addLast(int data) {
	        Node newNode = new Node(data);

	        if (head == null) {
	            head = newNode;
	            return;
	        }

	        Node temp = head;
	        while (temp.next != null) {
	            temp = temp.next;
	        }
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

	    // 1️⃣ Insert AFTER given data
	    public void insertAfter(int target, int newData) {
	        Node temp = head;

	        while (temp != null) {
	            if (temp.data == target) {
	                Node newNode = new Node(newData);
	                newNode.next = temp.next;
	                temp.next = newNode;
	                return;
	            }
	            temp = temp.next;
	        }

	        System.out.println("Value not found!");
	    }

	    // 2️⃣ Insert BEFORE given data
	    public void insertBefore(int target, int newData) {
	        // Case 1: Empty list
	        if (head == null) {
	            System.out.println("List is empty!");
	            return;
	        }

	        // Case 2: Insert before head
	        if (head.data == target) {
	            Node newNode = new Node(newData);
	            newNode.next = head;
	            head = newNode;
	            return;
	        }

	        Node prev = null;
	        Node curr = head;

	        while (curr != null) {
	            if (curr.data == target) {
	                Node newNode = new Node(newData);
	                prev.next = newNode;
	                newNode.next = curr;
	                return;
	            }
	            prev = curr;
	            curr = curr.next;
	        }

	        System.out.println("Value not found!");
	    }
	}

	public class Main {
	    public static void main(String[] args) {
	        SinglyLinkedList list = new SinglyLinkedList();

	        list.addLast(10);
	        list.addLast(20);
	        list.addLast(30);

	        System.out.println("Original List:");
	        list.display();

	        list.insertAfter(20, 25);
	        System.out.println("After inserting 25 AFTER 20:");
	        list.display();

	        list.insertBefore(20, 15);
	        System.out.println("After inserting 15 BEFORE 20:");
	        list.display();
	    }
	}

}
