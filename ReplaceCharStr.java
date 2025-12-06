package com.codegnan.stringexamples;

import java.util.Scanner;

public class ReplaceCharStr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	        Scanner sc = new Scanner(System.in);

	        String s = sc.nextLine();
	        int start = Integer.parseInt(sc.nextLine());
	        int end = Integer.parseInt(sc.nextLine());
	        String replacement = sc.nextLine();

	        StringBuffer sb = new StringBuffer(s);

	        // Replace characters from start (inclusive) to end (exclusive)
	        sb.replace(start, end, replacement);

	        System.out.println(sb.toString());
	    

	}

}
