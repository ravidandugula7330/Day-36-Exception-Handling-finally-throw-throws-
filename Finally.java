package com.codegnan.Excetions;

public class Finally {

	public static void main(String[] args) {
		/*try {
			System.out.println("in try block");
			int result=10/0;
			System.out.println("this wont print");
		}catch(ArithmeticException e) {
			System.out.println("in catch block :"+e.getMessage());
		}finally {
			System.out.println("in finally block cleanup activities");
		}
		System.out.println("program continues normally");
	}*/
		try {
			System.out.println("in try block");
			int result=10/0;
			System.out.println("this wont print");
		}catch(NullPointerException e) {
			System.out.println("in catch block :"+e.getMessage());
		}finally {
			System.out.println("in finally block cleanup activities");
		}
		System.out.println("program continues normally");
	}	
}
