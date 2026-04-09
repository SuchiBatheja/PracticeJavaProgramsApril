package com.qa.practice;

import java.util.Scanner;

public class FirstNonRepeatedCharacterFromString {
	
	public static String firstNonRepeatedNumber(String str) {
		String result="";
		
		for(int i=0;i<str.length();i++) {
			
			int count=0;
			if(str.charAt(i)!=' ') {
				
				for(int j=0;j<str.length();j++) {
					
					if(str.charAt(i)==str.charAt(j) && i!=j) {
						
						count++;
						break;
						
					}
				}
				
				if(count==0) {
					result=result+str.charAt(i);
					break;
					
				}
				
			}
			 
			
			
		
		}
		
		return result;
		
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String");
		
		String str= sc.nextLine();
		
		System.out.println("Answer is : "+firstNonRepeatedNumber(str));
		
		sc.close();
		
	}

}
