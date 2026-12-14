package com.oops.inheritance;

public class PersonalLoan extends LoanImpl {

	void getPersonalLoanDocInfo() {
		System.out.println("All Personal Loan Documents Submitted SuccessFully !!");
	}

	public static void main(String[] args) {

		System.out.println("Main Method Started ");
		System.out.println("Welcome to Vcube Personal Loan Banking");

		PersonalLoan pl = new PersonalLoan();
		if (pl.isPhoneValid() && pl.isAadharValid() && pl.isPanValid()) {
			double income = pl.getCustomerSalary();
			int cibil = pl.getCibilScare();
			int age = pl.ageInfo();

			if ((age > 22 && age <= 60) && (income >= 50000.00 && cibil > 300 && cibil <= 900)) {
				System.out.println("Congratualations !! You are Eligible for Personal Loan");
				double roi = pl.getROI();

				if (cibil >= 300 && cibil <= 600) {
					System.out.println("Poor Score ");
					roi += 3.5;
				} else if (cibil > 600 && cibil < 700) {
					System.out.println("Fair Score");
					roi += 2.5;
				} else if (cibil >= 700 && cibil < 750) {
					System.out.println("Good Score");
					roi = roi + 1.5;
				} else {
					roi += 1.0;
				}
				System.out.println("Your Rate Of Intrest Is :" + roi);
				System.out.println("As you entered your Address details are :" + pl.getAddressDetails());

			} else {
				System.out.println("Sorry !! Focus On Carrer First");
			}

		} else {
			System.out.println("Something Went  wrong Personal Details Check and Re-Enter ");
		}

		System.out.println("Main Method Ended ");

	}

}
