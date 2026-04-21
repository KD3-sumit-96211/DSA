package com.Q2;

class Node {
	int data;
	Node left, right;

	Node(int d) {
		data = d;
	}
}

public class Main {
	static Node findMin(Node root) {
		while (root.left != null)
			root = root.left;
		return root;
	}

	static Node findSuccessor(Node root, Node target) {
		if (root == null)
			return null;
		Node successor = null;
		while (root != null) {
			if (target.data < root.data) {
				successor = root;
				root = root.left;
			} else if (target.data > root.data) {
				root = root.right;
			} else {
				if (root.right != null) {
					successor = findMin(root.right);
				}
				break;
			}
		}
		return successor;
	}

	public static void main(String[] args) {
		Node root = new Node(20);
		root.left = new Node(10);
		root.right = new Node(30);
		root.left.left = new Node(5);
		root.left.right = new Node(15);
		root.right.left = new Node(25);
		root.right.right = new Node(35);

		Node target = root.left.right; // node with value 15
		Node succ = findSuccessor(root, target);
		if (succ != null)
			System.out.println("Successor of " + target.data + " = " + succ.data);
		else
			System.out.println("No successor exists for " + target.data);
	}
}
