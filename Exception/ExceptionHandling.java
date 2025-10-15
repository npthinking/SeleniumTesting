package com.Exception;

public class ExceptionHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a =9;
		int b=0;
		int result=0;
		try {
		result=a/b;
		}
		catch(ArithmeticException ae) 
		{
			System.out.println(ae);
		}
		System.out.println(result);
		System.out.println("");
		
//		finally {
//			System.out.println("Terminated");
//		}

	}

}
