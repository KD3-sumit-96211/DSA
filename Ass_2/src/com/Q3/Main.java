package com.Q3;

import java.util.Scanner;

class Node {
	int data;
	Node next;

	Node(int d) {
		data = d;
	}
}

class StackLL {
	Node top;

	void push(int data) {
		Node newNode = new Node(data);
		newNode.next = top;
		top = newNode;
	}

	void pop() {
		if (top == null) {
			System.out.println("Stack is empty");
			return;
		}
		System.out.println("Popped: " + top.data);
		top = top.next;
	}

	void display() {
		Node curr = top;
		while (curr != null) {
			System.out.print(curr.data + " ");
			curr = curr.next;
		}
		System.out.println();
	}
}

class QueueLL {
	Node front, rear;

	void enqueue(int data) {
		Node newNode = new Node(data);
		if (rear == null) {
			front = rear = newNode;
		} else {
			rear.next = newNode;
			rear = newNode;
		}
	}

	void dequeue() {
		if (front == null) {
			System.out.println("Queue is empty");
			return;
		}
		System.out.println("Dequeued: " + front.data);
		front = front.next;
		if (front == null)
			rear = null;
	}

	void display() {
		Node curr = front;
		while (curr != null) {
			System.out.print(curr.data + " ");
			curr = curr.next;
		}
		System.out.println();
	}
}

public class Main {
	public static void main(String[] args) {
		StackLL stack = new StackLL();
		QueueLL queue = new QueueLL();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("1.Push 2.Pop 3.Display Stack 4.Enqueue 5.Dequeue 6.Display Queue 7.Exit");
			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				stack.push(sc.nextInt());
				break;
			case 2:
				stack.pop();
				break;
			case 3:
				stack.display();
				break;
			case 4:
				queue.enqueue(sc.nextInt());
				break;
			case 5:
				queue.dequeue();
				break;
			case 6:
				queue.display();
				break;
			case 7:
				return;
			}
		}
	}
}
