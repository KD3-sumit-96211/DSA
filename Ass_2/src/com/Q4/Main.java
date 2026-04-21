package com.Q4;

class Node {
	int data;
	Node next;

	Node(int d) {
		data = d;
	}
}

class CircularLinkedList {
	Node tail;

	void addAtPosition(int data, int pos) {
		Node newNode = new Node(data);
		if (tail == null) {
			if (pos != 1)
				return;
			tail = newNode;
			tail.next = tail;
			return;
		}
		if (pos == 1) {
			newNode.next = tail.next;
			tail.next = newNode;
			return;
		}
		Node curr = tail.next;
		for (int i = 1; i < pos - 1 && curr != tail; i++) {
			curr = curr.next;
		}
		newNode.next = curr.next;
		curr.next = newNode;
		if (curr == tail)
			tail = newNode;
	}

	void deleteAtPosition(int pos) {
		if (tail == null)
			return;
		if (pos == 1) {
			if (tail.next == tail) {
				tail = null;
			} else {
				tail.next = tail.next.next;
			}
			return;
		}
		Node curr = tail.next;
		for (int i = 1; i < pos - 1 && curr.next != tail.next; i++) {
			curr = curr.next;
		}
		Node target = curr.next;
		if (target == tail)
			tail = curr;
		curr.next = target.next;
	}

	void display() {
		if (tail == null)
			return;
		Node curr = tail.next;
		do {
			System.out.print(curr.data + " ");
			curr = curr.next;
		} while (curr != tail.next);
		System.out.println();
	}
}

public class Main {
	public static void main(String[] args) {
		CircularLinkedList cll = new CircularLinkedList();
		cll.addAtPosition(10, 1);
		cll.addAtPosition(20, 2);
		cll.addAtPosition(30, 3);
		cll.addAtPosition(15, 2);
		cll.display();

		cll.deleteAtPosition(3);
		cll.display();

		cll.deleteAtPosition(1);
		cll.display();
	}
}
