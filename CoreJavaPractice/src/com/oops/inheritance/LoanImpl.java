package com.oops.inheritance;

import java.util.Scanner;

public class LoanImpl implements Loan {
	
	static Scanner sc=new Scanner(System.in);
	
	@Override
	public String getAddressDetails() {
		String address="";
		System.out.println("Enter Your Flat Number :");
		String flat=sc.next();
		System.out.println("Enter your Plot Details :");
		sc.nextLine();
		String plot=sc.nextLine();
		System.out.println("Enter Street : ");
		String street = sc.nextLine();
		System.out.println("Enter Your City :");
		String city=sc.next();
		System.out.println("Enter State & Country :");
		String state=sc.next();
		String country=sc.next();
		
		address = "Flat Number  : " + flat + ", " + "Plot Details : " + plot + ", " + "Street :  " + street + ", "
				+ "City  : " + city + ", " + "State & Country : " + state + "," + country;
		
		return address;
	}
	@Override
	public boolean isPhoneValid() {
		System.out.println("Enter Your Phone Number :");
		String phone=sc.next();
		boolean isPhoneValid=phone.matches("[6-9][0-9]{9}");
		return isPhoneValid;
	}
	@Override
	public boolean isAadharValid() {
		System.out.println("Enter Your Aadhar Number :");
		String aadhar=sc.next();
		boolean isAadharValid=aadhar.matches("[0-9]{12}");
		return isAadharValid;
		
	}
	@Override
	public boolean isPanValid() {
		System.out.println("Enter Your Pan Number :");
		String pan=sc.next();
		boolean isPanValid=pan.matches("[A-Z]{5}[0-9]{4}[A-Z]");
		return isPanValid;
	}
	@Override
	public double getCustomerSalary() {
		System.out.println("Enter Your Salary :");
		double salary=sc.nextDouble();
		return salary;
	}
	@Override
	public int getCibilScare() {
		System.out.println("Enter Your Cibil Score :");
		int cibil=sc.nextInt();
		return cibil;
	}
	@Override
	public int ageInfo() {
		System.out.println("Enter Your Age :");
		int age=sc.nextInt();
		return age;
	}
	@Override
	public double getROI() {
		
		return 9.5;
	}

}
