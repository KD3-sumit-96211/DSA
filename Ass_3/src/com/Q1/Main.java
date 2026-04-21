package com.Q1;

class Node {
	int data;
	Node next;

	Node(int d) {
		data = d;
	}
}

class Stack {
	Node top;

	void push(int d) {
		Node n = new Node(d);
		n.next = top;
		top = n;
	}

	int pop() {
		if (top == null)
			throw new RuntimeException("Empty");
		int val = top.data;
		top = top.next;
		return val;
	}

	boolean isEmpty() {
		return top == null;
	}
}

public class Main {
	static int evalPostfix(String expr) {
		Stack stack = new Stack();
		String[] tokens = expr.split(" ");
		for (String token : tokens) {
			if (token.matches("-?\\d+")) {
				stack.push(Integer.parseInt(token));
			} else {
				int b = stack.pop();
				int a = stack.pop();
				switch (token) {
				case "+":
					stack.push(a + b);
					break;
				case "-":
					stack.push(a - b);
					break;
				case "*":
					stack.push(a * b);
					break;
				case "/":
					stack.push(a / b);
					break;
				}
			}
		}
		return stack.pop();
	}

	static int evalPrefix(String expr) {
		Stack stack = new Stack();
		String[] tokens = expr.split(" ");
		for (int i = tokens.length - 1; i >= 0; i--) {
			String token = tokens[i];
			if (token.matches("-?\\d+")) {
				stack.push(Integer.parseInt(token));
			} else {
				int a = stack.pop();
				int b = stack.pop();
				switch (token) {
				case "+":
					stack.push(a + b);
					break;
				case "-":
					stack.push(a - b);
					break;
				case "*":
					stack.push(a * b);
					break;
				case "/":
					stack.push(a / b);
					break;
				}
			}
		}
		return stack.pop();
	}

	public static void main(String[] args) {
		String postfix = "12 3 4 * + 5 -";
		String prefix = "- + 12 * 3 4 5";
		System.out.println("Postfix Result: " + evalPostfix(postfix));
		System.out.println("Prefix Result: " + evalPrefix(prefix));
	}
}
