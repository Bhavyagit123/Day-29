package com.codegnan.stringexamples;

import java.util.Scanner;

public class DeleteFirstChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        StringBuilder sb = new StringBuilder(s);

        if (sb.length() > 0) {
            sb.deleteCharAt(0);   // delete first character
        }

        System.out.println(sb.toString());

	}

}
