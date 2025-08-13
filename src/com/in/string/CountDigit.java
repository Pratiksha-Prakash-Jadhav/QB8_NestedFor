package com.in.string;

import java.util.Scanner;

public class CountDigit {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your String: ");
		String s=sc.next();
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char digit=s.charAt(i);
			if(digit>'0' && digit<'9')
			{
				count++;
			}
		}
		System.out.println("Digit Count is: "+count);
	}
}
