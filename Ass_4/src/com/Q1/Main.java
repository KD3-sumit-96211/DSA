package com.Q1;

public class Main {
	static void printBinary(int n) {
		if (n > 1) {
			printBinary(n / 2);
		}
		System.out.print(n % 2);
	}

	public static void main(String[] args) {
		int num = 19;
		System.out.print("Binary of " + num + " = ");
		printBinary(num);
	}
}
