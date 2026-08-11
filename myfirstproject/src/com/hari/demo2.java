package com.hari;

import java.util.Scanner;

public class demo2 {
	Scanner sc=new Scanner(System.in);
	int marks;
	void m1()
	{
	System.out.println("enter the marks");
	marks=sc.nextInt();
	if(marks<10) {
		System.out.println("fail");
		//break;
	}
	else if(marks<40) {
		System.out.println("good");
		
		
		
	}
	else {
		System.out.println("excellent");
		
		
	}

	}
public static void main(String[]args)
{
	demo2 d=new demo2();
	d.m1();
	
}
}
