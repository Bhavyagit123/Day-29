package com.codegnan.stringexamples;

import java.util.Scanner;

public class StrSuffix {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String mainStr = sc.nextLine();
        String suffix = sc.nextLine();

        if (mainStr.endsWith(suffix)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

}
