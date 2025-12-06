package com.codegnan.stringexamples;

import java.util.Scanner;

public class StrPrefix {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String mainStr = sc.nextLine();
        String prefix = sc.nextLine();

        if (mainStr.startsWith(prefix)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

}
