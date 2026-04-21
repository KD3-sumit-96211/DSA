package com.Q3;

public class Main {
	static int findNthOccurrence(int[] arr, int key, int n) {
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == key) {
				count++;
				if (count == n)
					return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] arr = { 5, 3, 7, 3, 9, 3, 2 };
		int key = 3;
		int n = 2;
		int index = findNthOccurrence(arr, key, n);
		System.out.println("Index of " + n + "th occurrence of " + key + " = " + index);
	}
}
