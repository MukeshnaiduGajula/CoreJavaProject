
public class MethodOverriding {

	public static void main(String[] args) {
		RBI rbi = new RBI();
		rbi.rateOfInterest();
		
		ICICIBank icici = new ICICIBank();
		icici.rateOfInterest();
		
		HDFCBank hdfc = new HDFCBank();
		hdfc.rateOfInterest();
	}

}
