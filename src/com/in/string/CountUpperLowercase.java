package com.in.string;

import java.util.Scanner;

public class CountUpperLowercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your string: ");
		String s=sc.nextLine();
		int uppercase=0;
		int lowercase=0;
		
		for(int j=0;j<s.length();j++)
		{
			char ch=s.charAt(j);
			if(Character.isUpperCase(ch))
			{
				uppercase++;
			}
			else if(Character.isLowerCase(ch))
			{
				lowercase++;
			}
			
		}
		System.out.println("Uppercase letter is: "+uppercase);
		System.out.println("Lowercase letter is: "+lowercase);
	}

}
