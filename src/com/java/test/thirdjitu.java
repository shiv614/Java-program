package com.java.test;

import java.util.Scanner;

public class thirdjitu {

	protected void call(int a) {
		int b=39;
		System.out.println(a+b);
	}
	public static void main(String[]args) {
		thirdjitu sc=new thirdjitu();
		Scanner scanner=new Scanner(System.in);
//kuki pura consol loaded hai isiliya jab hmuser input le rhe hai ya run kr rhe hai to vo window show nhi ho rhi hai isliya hm isme system.out.println(""); use karenge function ki call karane se pehle.
		System.out.println("");
		int x=scanner.nextInt();
		sc.call(x);
	}
}
