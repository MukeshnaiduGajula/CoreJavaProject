
public class TestBankOverriding {
	
	public static void main(String[] args) {
		ReserveBank rb = new ReserveBank();
		rb.interest();
		
		CanaraBank canarabank = new CanaraBank();
		canarabank.interest();
		
		AxisBank ab = new AxisBank();
		ab.interest();
	}

}
