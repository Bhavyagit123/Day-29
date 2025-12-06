package com.codegnan.stringexamples;

import java.util.Scanner;

public class CountOccurencesOfChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char ch = sc.nextLine().charAt(0);
        int start = Integer.parseInt(sc.nextLine());
        int end = Integer.parseInt(sc.nextLine());

        int count = 0;

        // Count from start (inclusive) to end (exclusive)
        for (int i = start; i < end; i++) {
            if (s.charAt(i) == ch) {
                count++;
            }
        }

        System.out.println(count);

	}

}
