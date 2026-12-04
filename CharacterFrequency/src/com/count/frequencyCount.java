package com.count;

public class frequencyCount {

	public static void main(String[] args) {
		String str = "Hellooo";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (str.indexOf(ch) == i) {
				int count = 0;
				for (int j = 0; j < str.length(); j++) {
					if (ch == str.charAt(j)) {
						count++;
					}
				}
				System.out.println(ch + " = " + count);
			}
		}

	}
}
