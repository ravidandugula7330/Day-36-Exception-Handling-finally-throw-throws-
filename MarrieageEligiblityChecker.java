package com.codegnan.Excetions;

public class MarrieageEligiblityChecker {
	
	public void checkEligibility(int age) throws TooYoungException, TooOldException {
		if(age<18) {
			throw new TooYoungException("marriage cannot be approved : because age is below 18 years");
		}else {
			if(age>60) {
				throw new TooOldException("marraiage cannot be approved : because age is above 60 years");
			}else {
				System.out.println("merriage Approved! will be processed soon");
			}
		}
	}

	public static void main(String[] args) {
		MarrieageEligiblityChecker checker=new MarrieageEligiblityChecker();
		try {
			checker.checkEligibility(25);
		} catch (TooYoungException | TooOldException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
