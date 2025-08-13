package com.in.string;

import java.util.Scanner;

public class ConvertLowerToUpper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your name: ");
		String name=sc.nextLine();
		String uppercase="";
		for(int i=0;i<name.length();i++)
		{
			char c=name.charAt(i);
			if(c>='a' && c<='z')
			{
				System.out.print(c);
			}
			
		}
		System.out.println("\n Your Name display in uppercase letter: "+name.toUpperCase());
		System.out.println("Your Name display in lowercase letter: "+name.toLowerCase());
		
	}

}
