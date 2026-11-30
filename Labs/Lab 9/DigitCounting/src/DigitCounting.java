/*
 Author: Nadia Riley
 Title: Lab 9 Programming Assignment (Problem 2)
 Email: rilen01@purdue.edu
 Date: December 3, 2026
 Description: Count how many times a specified digit appear in a user-input integer using recursion.
*/
import java.util.Scanner;
public class DigitCounting {
	// Recursive method
	public static int countDigit(int n, int d) {
		// Base case
		if (n < 10) {
			if (n == d) {
				return 1;
			} else {
				return 0;
			}
		}
		// Recursive case
		if(n % 10 == d) {
			return countDigit(n / 10, d) + 1;
		}else {
			return countDigit(n / 10, d);
		}
	}
	// Main method
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter an integer: ");
		int number = scan.nextInt();
		System.out.print("Enter a digit: ");
		int digit = scan.nextInt();
		System.out.println("The digit " + digit + " appears " + countDigit(number, digit) + " times in " + number + ".");
		scan.close();
	}
}
