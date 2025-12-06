package com.codegnan.stringexamples;

import java.util.Scanner;

public class ReplaceAllOccurancesOfChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char oldChar = sc.nextLine().charAt(0);
        char newChar = sc.nextLine().charAt(0);

        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == oldChar) {
                sb.setCharAt(i, newChar);   // replace character
            }
        }

        System.out.println(sb.toString());

	}

}
