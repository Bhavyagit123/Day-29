package com.codegnan.stringexamples;

import java.util.Scanner;

public class AppendStrAndRev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        StringBuilder sb = new StringBuilder();

        sb.append(s1);
        sb.append(s2);

        sb.reverse();

        System.out.println(sb.toString());

	}

}
