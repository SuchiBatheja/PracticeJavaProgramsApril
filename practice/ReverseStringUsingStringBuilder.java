package com.qa.practice;

import java.util.Scanner;

public class ReverseStringUsingStringBuilder {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String to reverse: ");
		
		String str= sc.nextLine();
		
		StringBuilder sb = new StringBuilder();
		
		sb.append(str);
		
		sb.reverse();
		
		System.out.println(sb);
		
		sc.close();
		
		
	}

}
