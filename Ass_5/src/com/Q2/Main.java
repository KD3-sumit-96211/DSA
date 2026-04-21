package com.Q2;

public class Main {
	static void countWords(String text) {
		String[] words = text.split("\\s+");
		boolean[] visited = new boolean[words.length];

		for (int i = 0; i < words.length; i++) {
			if (visited[i])
				continue;
			int count = 1;
			for (int j = i + 1; j < words.length; j++) {
				if (words[i].equals(words[j])) {
					count++;
					visited[j] = true;
				}
			}
			System.out.println(words[i] + " : " + count);
		}
	}

	public static void main(String[] args) {
		String line = "this is a test this is only a test";
		countWords(line);
	}
}
