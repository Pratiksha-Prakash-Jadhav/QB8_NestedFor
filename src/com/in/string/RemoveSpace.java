package com.in.string;

import java.util.Scanner;

public class RemoveSpace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your string: ");
		String s=sc.nextLine();
//		String result="";
//		for(int i=0;i<s.length();i++)
//		{
//			char c=s.charAt(i);
//			 if(c!=' ')
//			 {
//				 result=result+c;
//			 }
//		}
//		System.out.println(result);
		//or
		
		System.out.println("Replace Space :"+s.replaceAll(" ", ""));
	}

}
