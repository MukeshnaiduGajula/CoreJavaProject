
public class ReserveBank {
	
	public void interest() {
		System.out.println("interest is 1%");
	}
}

class CanaraBank extends ReserveBank {
	
	public void interest() {
		System.out.println("interest is 2%");
	}
}

class AxisBank extends ReserveBank {
	public void interest() {
		System.out.println("interest is 3%");
	}
}
