package com.in.string;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		String name="pratiksha";
		String reversed="";
		for(int i=name.length()-1;i>=0;i--)
		{
			char c=name.charAt(i);
			reversed=reversed+c;
//			reversed=reversed+name.charAt(i);
		}
		System.out.println("Reverse String is: "+reversed);
	}

}
