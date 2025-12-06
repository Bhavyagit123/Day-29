package com.codegnan.stringexamples;

import java.util.Scanner;

public class LongestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String line = sc.nextLine();
        String[] words = line.split(" ");

        String longest = "";
        
        for (String w : words) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }

        System.out.println(longest);


	}

}
