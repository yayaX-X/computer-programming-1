public class LengthConverter {
	// Field declarations
	private static int metersToFeetCount;
	private static int feetToMetersCount;
	// Getter methods
	public static int getMeterToFeetCount() {
		return metersToFeetCount;
	}
	public static int getFeetToMeterCount() {
		return feetToMetersCount;
	}
	//  Conversion methods
	public static double metersToFeet(double m) {
		metersToFeetCount++; 
		double feet =  m * 3.28;
		return feet;
	}
	public static double feetToMeters(double f) {
		feetToMetersCount++;
		double meters = f / 3.28;
		return meters;
	}
}
