package com.codegnan.stringexamples;

import java.util.Scanner;

public class CompressStrUsingCharCounts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        StringBuilder compressed = new StringBuilder();

        int count = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(s.charAt(i - 1));
                compressed.append(count);
                count = 1;
            }
        }

        // Append the last character count
        compressed.append(s.charAt(s.length() - 1));
        compressed.append(count);

        // Return original if compressed is longer
        if (compressed.length() > s.length()) {
            System.out.println(s);
        } else {
            System.out.println(compressed.toString());
        }

	}

}
