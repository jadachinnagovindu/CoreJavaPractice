package com.exceptions;

import java.util.Scanner;

//Custom Exception Classes
class InvalidLicenseNumberException extends Exception {
	public InvalidLicenseNumberException(String message) {
		super(message);
	}
}

class InvalidAgeForRegistratonException extends Exception {
	public InvalidAgeForRegistratonException(String message) {
		super(message);
	}
}

class DrivingTestNotQualifiedException extends Exception {
	public DrivingTestNotQualifiedException(String message) {
		super(message);
	}
}

class InsufficientAmountException extends Exception {
	public InsufficientAmountException(String message) {
		super(message);
	}
}

//Vehicle Registration Class (spelled as requested in prompt)
class VechileRegistration {
	int customerAge;
	String licenseNumber;
	boolean isDriveTestQualified;
	double amount;

	// Method to validate all fields and throw corresponding exceptions
	public void validateRegistration() throws InvalidLicenseNumberException, InvalidAgeForRegistratonException,
			DrivingTestNotQualifiedException, InsufficientAmountException {

		// c) Check if license number length is below 8
		if (licenseNumber == null || licenseNumber.trim().length() < 8) {
			throw new InvalidLicenseNumberException("License number must be at least 8 characters long.");
		}

		// d) Check if age is less than 18
		if (customerAge < 18) {
			throw new InvalidAgeForRegistratonException("Customer age must be 18 or older for registration.");
		}

		// e) Check if driving test is qualified
		if (!isDriveTestQualified) {
			throw new DrivingTestNotQualifiedException("Customer has not qualified the driving test.");
		}

		// f) Check if amount is below 1500
		if (amount < 1500) {
			throw new InsufficientAmountException("Registration amount must be at least 1500.");
		}

		// If all checks pass
		System.out.println("\nRegistration successful");
	}
}

//Main Class to run the program
public class VehicleRegistration {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		VechileRegistration registration = new VechileRegistration();

		try {
			// b) Ask every field data from console
			System.out.print("Enter Customer Age: ");
			String ageInput = scanner.nextLine();
			if (ageInput.trim().isEmpty()) {
				throw new IllegalArgumentException("Age data not found.");
			}
			registration.customerAge = Integer.parseInt(ageInput.trim());

			System.out.print("Enter License Number: ");
			registration.licenseNumber = scanner.nextLine();
			if (registration.licenseNumber.trim().isEmpty()) {
				throw new IllegalArgumentException("License number data not found.");
			}

			System.out.print("Is Driving Test Qualified? (true/false): ");
			String testInput = scanner.nextLine();
			if (testInput.trim().isEmpty()) {
				throw new IllegalArgumentException("Driving test qualification data not found.");
			}
			if (!testInput.equalsIgnoreCase("true") && !testInput.equalsIgnoreCase("false")) {
				throw new IllegalArgumentException("Please enter 'true' or 'false' for test qualification.");
			}
			registration.isDriveTestQualified = Boolean.parseBoolean(testInput.trim());

			System.out.print("Enter Registration Amount: ");
			String amountInput = scanner.nextLine();
			if (amountInput.trim().isEmpty()) {
				throw new IllegalArgumentException("Amount data not found.");
			}
			registration.amount = Double.parseDouble(amountInput.trim());

			// Validate the inputs
			registration.validateRegistration();

		} catch (InvalidLicenseNumberException | InvalidAgeForRegistratonException | DrivingTestNotQualifiedException
				| InsufficientAmountException e) {
			System.out.println("\nRegistration Failed: " + e.getMessage());
		} catch (NumberFormatException e) {
			System.out.println("\nInput Error: Invalid number format entered.");
		} catch (IllegalArgumentException e) {
			System.out.println("\nInput Error: " + e.getMessage());
		} finally {
			scanner.close();
		}
	}
}
