package com.codegnan.Excetions;

public class Throw {

	public static void main(String[] args) {
		/*throw new ArithmeticException("Divisible by zero");*/
		int num=10;
		if(num>0) {
			throw new IllegalArgumentException("number must be positive");
		}else {
			System.out.println("hi");
		}
	}

}
