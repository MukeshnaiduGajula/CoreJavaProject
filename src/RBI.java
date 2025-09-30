
public class RBI {
	
	public void rateOfInterest() {
		System.out.println("RBI rate of interest is 8.0%");
	}

}

class HDFCBank extends RBI {
	
	public void rateOfInterest() {
		System.out.println("HDFCBank rate of interest is 8.5%");
	}
}

class ICICIBank extends RBI {
	public void rateOfInterest() {
		System.out.println("ICICIBank rate of interest is 7.5%");
	}
} 