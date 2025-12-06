package com.codegnan.stringexamples;

import java.util.Scanner;

public class InsertStr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String base = sc.nextLine();
        int index = Integer.parseInt(sc.nextLine());
        String toInsert = sc.nextLine();

        StringBuffer sb = new StringBuffer(base);
        sb.insert(index, toInsert);

        System.out.println(sb.toString());

	}

}
