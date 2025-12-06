package com.codegnan.stringexamples;

import java.util.Scanner;

public class CountNoOfVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        String s = sc.nextLine();
	        int count = 0;

	        for (int i = 0; i < s.length(); i++) {
	            char c = s.charAt(i);

	            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
	                count++;
	            }
	        }

	        System.out.println(count);

	}

}
