package com.in.string;

import java.util.Scanner;

public class ReplaceVowelsWithStar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your string: ");
		String s=sc.next();
		String c1="";
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u' || c=='A'
					|| c=='E' || c=='I' || c=='O' || c=='U')
			{
				c1=c1+'*';
			}
			else
			{
				c1=c1+c;
			}
		}
		System.out.println(c1);
	}

}
