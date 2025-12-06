package com.codegnan.stringexamples;

import java.util.Scanner;

public class DeleteAllOccurrencesOfChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char ch = sc.nextLine().charAt(0);

        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == ch) {
                sb.deleteCharAt(i);
                i--;    // adjust index after deletion
            }
        }

        System.out.println(sb.toString());

	}

}
