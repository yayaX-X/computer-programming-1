/*
 Author: Nadia Riley
 Title: Lab 9 Programming Assignment (Problem 1)
 Email: rilen01@purdue.edu
 Date: December 3, 2026
 Description: Print each digit of a user-input positive integer through recursion.
*/
import java.util.Scanner;
public class DigitPrinting {

	// Recursive method
	public static void printDigits(int x) {
		// Base case
		if (x < 10) {
			System.out.println(x);
			return;
		}
		// Recursive call
		printDigits(x / 10);
		// Stack unwinding
		System.out.println(x % 10);
	}
	
	// Main method
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter an integer: ");
		int num = scan.nextInt();
		printDigits(num);
		scan.close();
	}
}
