package com.codegnan.stringexamples;

import java.util.Scanner;

public class StrAnagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // Read input
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        // Remove spaces and convert to lowercase
        s1 = s1.replace(" ", "").toLowerCase();
        s2 = s2.replace(" ", "").toLowerCase();

        // If lengths differ, they cannot be anagrams
        if (s1.length() != s2.length()) {
            System.out.println("Not Anagrams");
            return;
        }

        // Remove characters of s1 from s2 one by one
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);

            int index = s2.indexOf(ch); // find char in s2
            if (index == -1) {
                System.out.println("Not Anagrams");
                return;
            }

            // Remove the found character from s2
            s2 = s2.substring(0, index) + s2.substring(index + 1);
        }

        // If s2 is empty, all characters matched
        if (s2.length() == 0) {
            System.out.println("Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }

	}

}
