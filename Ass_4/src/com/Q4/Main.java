package com.Q4;

public class Main {
	static int findLastOccurrence(int[] arr, int key) {
		int index = -1;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == key) {
				index = i;
			}
		}
		return index;
	}

	public static void main(String[] args) {
		int[] arr = { 5, 3, 7, 3, 9, 3, 2 };
		int key = 3;
		int index = findLastOccurrence(arr, key);
		System.out.println("Last occurrence of " + key + " = " + index);
	}
}
