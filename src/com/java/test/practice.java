package com.java.test;

import java.util.Scanner;

public class practice {
//practice question 1
       public void add(int a,int b) {
       	 
       	 System.out.println(a+b);
        }
//	question 2
        public void multiply(int a,int b) {
        	 System.out.println(a*b);
         }
//	question 3
	public void divide(int a ,int b) {
		System.out.println(a/b);
	}
	public void loops(int a) {
		if (a>=18) {
			System.out.println("You are adult ");
		}
		else {
		System.out.println("you are teenageer");
	}
	}
	public void hello(int a ) {
        		
	}
        public static void  main(String[]args) {
       		Scanner sc=new Scanner(System.in);
       		int x=sc.nextInt();
      		practice a=new practice();
       		if (x>0) {
       			System.out.println(x+ "is positive number");
       		}
      		else if(x<0) {
     			System.out.println(x+ "is negative number");
      		}
     		else {
      			System.out.println(x+ "is neutral/zero");
       		}
       		
       	     a.hello(x);
       		
       	}
}

