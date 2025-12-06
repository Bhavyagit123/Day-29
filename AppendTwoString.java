package com.codegnan.stringexamples;

import java.util.Scanner;

public class AppendTwoString {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        StringBuffer sb = new StringBuffer();
        sb.append(s1);
        sb.append(s2);

        System.out.println(sb.toString());
    }
}


