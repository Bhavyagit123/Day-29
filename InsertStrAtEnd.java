package com.codegnan.stringexamples;

import java.util.Scanner;

public class InsertStrAtEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        String base = sc.nextLine();
        String toInsert = sc.nextLine();

        StringBuffer sb = new StringBuffer(base);

        sb.append(toInsert);   // insert at end

        System.out.println(sb.toString());

	}

}
