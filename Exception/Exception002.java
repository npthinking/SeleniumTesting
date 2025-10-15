package com.Exception;


public class Exception002 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=9;
		int b=0;
		int result=0;
		try {
			result=a/b;
		}
		catch(ArithmeticException ae)
		{
			
		}
		System.out.println(result);

	}

}
