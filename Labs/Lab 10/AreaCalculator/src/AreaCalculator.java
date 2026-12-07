/*
 Author: Nadia Riley
 Title: Lab 10 Programming Assignment (Problem 1)
 Email: rilen01@purdue.edu
 Date: December 6, 2026
 Description: Program that calculates the area of a circle, rectangle, and cylinder using overloaded static methods.
*/

public class AreaCalculator {
	// Circle area
	public static double area(double r) {
		double area = Math.PI * (r * r);
		return area;
	}
	// Rectangle area
	public static double area(double w, double l) {
		double area = w * l;
		return area;
	}
	// Cylinder area
	public static double area(float r, float h) {
		double area = Math.PI * (r * r) * h;
		return area;
	}
	// Main method
	public static void main(String[] args) {
		System.out.println("Area of circle with radius 5.0: " + area(5.0));
		System.out.println("Area of rectangle 4.0 x 6.0: " + area(4.0, 6.0));
		System.out.println("Area of cylinder with radius 3.0 and height 10.0: " + area(3.0f, 10.0f));
	}

}
