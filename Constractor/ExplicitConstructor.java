package com.Constractor;

public class ExplicitConstructor {
	
public int i;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExplicitConstructor e = new ExplicitConstructor(40);
		System.out.println(e.i);	
		
	}

//	}
//	public ExplicitConstructor() {
//		i= 20;
//		System.out.println(i);
//	}
	public ExplicitConstructor(int a) {
		i=a;
	}

}
