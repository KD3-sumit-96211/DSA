package com.Q1;

import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node(int d) {
        data = d;
    }
}

class CircularLinkedList {
    Node tail;

    void insertFront(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
        }
    }

    void insertEnd(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
            tail = newNode;
        }
    }

    void deleteFront() {
        if (tail == null) return;
        if (tail.next == tail) {
            tail = null;
        } else {
            tail.next = tail.next.next;
        }
    }

    void deleteEnd() {
        if (tail == null) return;
        if (tail.next == tail) {
            tail = null;
        } else {
            Node curr = tail.next;
            while (curr.next != tail) {
                curr = curr.next;
            }
            curr.next = tail.next;
            tail = curr;
        }
    }

    void display() {
        if (tail == null) return;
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
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1.Insert Front 2.Insert End 3.Delete Front 4.Delete End 5.Display 6.Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: cll.insertFront(sc.nextInt()); break;
                case 2: cll.insertEnd(sc.nextInt()); break;
                case 3: cll.deleteFront(); break;
                case 4: cll.deleteEnd(); break;
                case 5: cll.display(); break;
                case 6: return;
            }
        }
    }
}

