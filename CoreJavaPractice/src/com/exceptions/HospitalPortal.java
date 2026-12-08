package com.exceptions;

import java.util.Scanner;

//2. ⁠Write a Java Program To Create An Hospital Portal that accept patient id, reason for sickness , amountToPay
//-If id is not given throw InvalidPatientIdException 
//-if reason is null throw InvalidReasonException
//-if Amount is negitive or Zero Throw InvalidAmountException

//1. Custom Exception for Invalid Patient ID
class InvalidPatientIdException extends Exception {
	public InvalidPatientIdException(String message) {
		super(message);
	}
}

//2. Custom Exception for Invalid Reason
class InvalidReasonException extends Exception {
	public InvalidReasonException(String message) {
		super(message);
	}
}

//3. Custom Exception for Invalid Amount
class InvalidAmountException extends Exception {
	public InvalidAmountException(String message) {
		super(message);
	}
}

//Main Hospital Portal Class
public class HospitalPortal {

	// Method to validate and register patient details
	public static void registerPatient(String patientId, String reason, double amountToPay)
			throws InvalidPatientIdException, InvalidReasonException, InvalidAmountException {

		// Check if Patient ID is null or empty
		if (patientId == null || patientId.trim().isEmpty()) {
			throw new InvalidPatientIdException("Error: Patient ID must be provided.");
		}

		// Check if Reason is null or empty
		if (reason == null || reason.trim().isEmpty()) {
			throw new InvalidReasonException("Error: Reason for sickness cannot be null or empty.");
		}

		// Check if Amount is negative or zero
		if (amountToPay <= 0) {
			throw new InvalidAmountException("Error: Amount to pay must be greater than zero.");
		}

		// If all inputs are valid
		System.out.println("\n--- Patient Registered Successfully ---");
		System.out.println("Patient ID : " + patientId);
		System.out.println("Reason     : " + reason);
		System.out.println("Amount Paid: " + amountToPay);
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		try {
			System.out.print("Enter Patient ID: ");
			String patientId = scanner.nextLine();

			System.out.print("Enter Reason for Sickness: ");
			String reason = scanner.nextLine();
			// Simulate passing null if user enters "null" literally
			if (reason.equalsIgnoreCase("null")) {
				reason = null;
			}

			System.out.print("Enter Amount to Pay: ");
			double amountToPay = scanner.nextDouble();

			// Process registration
			registerPatient(patientId, reason, amountToPay);

		} catch (InvalidPatientIdException | InvalidReasonException | InvalidAmountException e) {
			System.out.println("\nRegistration Failed! " + e.getMessage());
		} catch (Exception e) {
			System.out.println("\nInvalid input format. Please enter valid data.");
		} finally {
			scanner.close();
		}
	}
}
