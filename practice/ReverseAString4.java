package com.qa.practice;

import java.util.Scanner;

public class ReverseAString4 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a string to reverse");
		
		String str=sc.nextLine();
		
		for(int i=0;i<str.length()-1;i--) {
			
			System.out.println(str.charAt(i));
			
		}
		
		sc.close();
		
	}

}
