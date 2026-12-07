/*
 Author: Nadia Riley
 Title: Project 3 Programming Assignment
 Email: rilen01@purdue.edu
 Date: December 6, 2026
 Description: Convert the units for length, weight, and/or temperature using user-input values.
*/
import java.util.Scanner;
public class UnitConverter {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int choice = 0;
		int conversion = 0;
		double value = 0;
		double result = 0;
		// Display main menu
		while (choice != 4) {
			System.out.println("--- Unit Converter ---");
			System.out.println("1. Length (Meters Feet)");
			System.out.println("2. Weight (Kg Pounds)");
			System.out.println("3. Temperature (C F)");
			System.out.println("4. Exit");
			System.out.print("Enter your choice: ");
			choice = scan.nextInt();
			// Display sub-menus and results
			switch (choice) {
			case 1:
				System.out.println("1. Meters to Feet");
				System.out.println("2. Feet to Meters");
				System.out.print("Choose conversion: ");
				conversion = scan.nextInt();
				System.out.print("Enter value: ");
				value = scan.nextDouble();
				if(conversion == 1) {
					result = LengthConverter.metersToFeet(value);
					System.out.printf("%.2f meters = %.2f feet%n", value, result);
					System.out.println();
				} else if (conversion == 2) {
					result = LengthConverter.feetToMeters(value);
					System.out.printf("%.2f feet = %.2f meters%n", value, result);
					System.out.println();
				}
				break;
			case 2:
				System.out.println("1. Kilograms to Pounds");
				System.out.println("2. Pounds to Kilograms");
				System.out.print("Choose conversion: ");
				conversion = scan.nextInt();
				System.out.print("Enter value: ");
				value = scan.nextDouble();
				if(conversion == 1) {
					result = WeightConverter.kgsToLbs(value);
					System.out.printf("%.2f kg = %.2f pounds%n", value, result);
					System.out.println();
				} else if (conversion == 2) {
					result = WeightConverter.lbsToKgs(value);
					System.out.printf("%.2f pounds = %.2f kg%n", value, result);
					System.out.println();
				}
				break;
			case 3:
				System.out.println("1. Celsius to Fahrenheit");
				System.out.println("2. Fahrenheit to Celsius");
				System.out.print("Choose conversion: ");
				conversion = scan.nextInt();
				System.out.print("Enter value: ");
				value = scan.nextDouble();
				if(conversion == 1) {
					result = TemperatureConverter.celsiusToFahrenheit(value);
					System.out.printf("%.2f °C = %.2f °F%n", value, result);
					System.out.println();
				} else if (conversion == 2) {
					result = TemperatureConverter.fahrenheitToCelsius(value);
					System.out.printf("%.2f °F = %.2f °C%n", value, result);
					System.out.println();
				}
				break;
			}
		}
		// Display final statistics 
		System.out.println("Exiting... Here are the usage statistics:");
		System.out.println();
		System.out.println("Length conversions:");
		System.out.println("- Meters to Feet: " + LengthConverter.getMeterToFeetCount());
		System.out.println("- Feet to Meters: " + LengthConverter.getFeetToMeterCount());
		System.out.println("Weight conversions:");
		System.out.println("- Kilograms to Pounds: " + WeightConverter.getKgToLbsCount());
		System.out.println("- Pounds to Kilograms: " + WeightConverter.getLbsToKgCount());
		System.out.println("Temperature conversions:");
		System.out.println("- Celsius to Fahrenheit: " + TemperatureConverter.getCelsiusToFahrenheitCount());
		System.out.println("- Fahrenheit to Celsius: " + TemperatureConverter.getFahrenheitToCelsiusCount());
		
		scan.close();
	}
}