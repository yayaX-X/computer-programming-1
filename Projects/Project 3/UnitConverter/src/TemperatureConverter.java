public class TemperatureConverter {
	// Field declarations
	private static int celsiusToFahrenheitCount;
	private static int fahrenheitToCelsiusCount;
	// Getter methods
	public static int getCelsiusToFahrenheitCount() {
		return celsiusToFahrenheitCount;
	}
	public static int getFahrenheitToCelsiusCount() {
		return fahrenheitToCelsiusCount;
	}
	//  Conversion methods
	public static double celsiusToFahrenheit(double c) {
		celsiusToFahrenheitCount++;
		double fahrenheit = (c * (9.0/5.0)) + 32;
		return fahrenheit;
	}
	public static double fahrenheitToCelsius(double f) {
		fahrenheitToCelsiusCount++;
		double celsius = (f - 32) * (5.0/9.0);
		return celsius;
	}
}
