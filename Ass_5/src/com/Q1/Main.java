package com.Q1;

public class Main {
	static int findMode(int[] arr) {
		int mode = arr[0];
		int maxCount = 0;

		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[j] == arr[i]) {
					count++;
				}
			}
			if (count > maxCount) {
				maxCount = count;
				mode = arr[i];
			}
		}
		return mode;
	}

	public static void main(String[] args) {
		int[] arr = { 5, 3, 9, 3, 7, 5, 3, 2, 5, 5 };
		System.out.println("Mode of array = " + findMode(arr));
	}
}
