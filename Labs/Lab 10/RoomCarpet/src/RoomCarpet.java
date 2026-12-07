/*
 Author: Nadia Riley
 Title: Lab 10 Programming Assignment (Problem 2)
 Email: rilen01@purdue.edu
 Date: December 6, 2026
 Description: Calculate the cost to carpet a rectangular room using instance methods.
*/

import java.util.Scanner;
public class RoomCarpet {
	// Class fields
	private int length;
	private int width;
	private int costPerSqFt;
	// Class constructor
	public RoomCarpet(int length, int width, int costPerSqFt) {
		this.length = length;
		this.width = width;
		this.costPerSqFt = costPerSqFt;
	}
	// Area calculation method
	public double area() {
		double area = width * length;
		return area;
	}
	// Total cost calculation method
	public double totalCost() {
		double total = area() * costPerSqFt;
		return total;
	}
	// Main method
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter room length: ");
		int length = scan.nextInt();
		System.out.print("Enter room width: ");
		int width = scan.nextInt();
		System.out.print("Enter cost per square foot: ");
		int costPerSqFt = scan.nextInt();
		// Object constructor
		RoomCarpet room = new RoomCarpet(length, width, costPerSqFt);
		System.out.print("Total carpet cost: $" + room.totalCost());
		scan.close();
	}

}
