package com.java.test;
import java.util.Scanner;

class hello {
	public  void c(int a) {
		int b=30;
		System.out.println(a+b);
	}
}
public class NewClass {
	public static void main(String[] args) {
		  hello xyz=new hello();
		  System.out.println("enetr input ");
		  Scanner scanner=new Scanner(System.in);
		  int x=scanner.nextInt();
		  xyz.c(x);
		  
	}
      
       
}
