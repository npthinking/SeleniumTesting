package com.Collection;

public class ObjectArrayExample {

	public static void main(String[] args) {
		//Object array_name[] = new Object[4];
		Object ar[] = new Object[4];
		ar[0]=40;
		ar[1]=78.90;
		ar[2]="N";
		ar[3]="LiveTech";
		
		for(int i=0;i<ar.length;i++) {
			System.out.println(ar[i]);
		}
		System.out.println("**********************************");
		
		for(Object index: ar) {
			System.out.println(index);
		}
		

	}

}
