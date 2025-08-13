package com.in.string;

import java.util.Scanner;

public class CountConsonent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your String: ");
		String s=sc.next();
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(c!='a' || c!='e' || c!='i' || c!='o' || c!='u'
					|| c!='A' || c!='E' || c!='I' || c!='O' || c!='U')
			{
				count++;
			}
			
		}
		System.out.println("Consonent are: "+count);
	}

}
