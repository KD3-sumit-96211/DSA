package com.Q1;

class Node {
	int data;
	Node left, right;

	Node(int d) {
		data = d;
	}
}

public class Main {
	static int getLevel(Node root, int key, int level) {
		if (root == null)
			return -1;
		if (root.data == key)
			return level;
		if (key < root.data)
			return getLevel(root.left, key, level + 1);
		else
			return getLevel(root.right, key, level + 1);
	}

	public static void main(String[] args) {
		Node root = new Node(15);
		root.left = new Node(10);
		root.right = new Node(20);
		root.left.left = new Node(8);
		root.left.right = new Node(12);
		root.right.left = new Node(17);
		root.right.right = new Node(25);

		int key = 12;
		int level = getLevel(root, key, 1);
		System.out.println("Level of " + key + " = " + level);
	}
}
