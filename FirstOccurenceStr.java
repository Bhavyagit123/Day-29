package com.codegnan.stringexamples;

import java.util.Scanner;

public class FirstOccurenceStr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String sub = sc.nextLine();

        StringBuffer sb = new StringBuffer(s);

        int index = sb.indexOf(sub);  // find first occurrence

        if (index != -1) {
            sb.delete(index, index + sub.length());  // delete that substring
        }

        System.out.println(sb.toString());

	}

}
