public class WeightConverter {
	// Field declarations
	private static int kgToLbsCount;
	private static int lbsToKgCount;
	// Getter methods
	public static int getKgToLbsCount() {
		return kgToLbsCount;
	}
	public static int getLbsToKgCount() {
		return lbsToKgCount;
	}
	//  Conversion methods
	public static double kgsToLbs(double k) {
		kgToLbsCount++;
		double lbs = k * 2.2;
		return lbs;
	}
	public static double lbsToKgs(double p) {
		lbsToKgCount++;
		double kgs = p / 2.2;
		return kgs;
	}
}
