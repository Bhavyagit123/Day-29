package com.codegnan.stringexamples;

import java.util.Scanner;

public class RemoveDupChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        StringBuilder result = new StringBuilder();

        boolean[] seen = new boolean[256];  // to track visited characters

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (!seen[c]) {       // first time seeing this character
                result.append(c);
                seen[c] = true;
            }
        }

        System.out.println(result.toString());

	}

}
