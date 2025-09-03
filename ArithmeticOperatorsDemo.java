package com.codegnan.fundamentals;

import java.util.Scanner;

public class ArithmeticOperatorsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*System.out.println(10/2);
		System.out.println(10/0);*/
		int a=10,b=20, c=30;
		String d="codegnan";
	/*	System.out.println(a+b+c+d);
		System.out.println(b+c+a+d);
		System.out.println(c+d+b+a);
		System.out.println(d+a+b+c);*/
		Scanner sc = new Scanner(System.in);
		/*System.out.println("Enter the Number : ");
		int num=sc.nextInt();
		String result=num%2==0?"it is even":"it is odd";
		System.out.println(result);*/
		System.out.println("Enter the year :");
		int year=sc.nextInt();
		boolean isleapyear=(year%4==0)&&(year%100!=0||year%400==0);
		String result=isleapyear?"is leap year":"not a leap year";
		System.out.println(result);
		
		


	}

}
