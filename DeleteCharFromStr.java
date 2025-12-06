package com.codegnan.stringexamples;

import java.util.Scanner;

public class DeleteCharFromStr {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int start = Integer.parseInt(sc.nextLine());
        int end = Integer.parseInt(sc.nextLine());

        StringBuffer sb = new StringBuffer(s);

        // delete characters from start index (inclusive) to end index (exclusive)
        sb.delete(start, end);

        System.out.println(sb.toString());
    }

}
