package Ass;

public class PhoneNumber {
	
	public static void main(String[] args) {
		String s = "9963923468";
		
		try {
			if(isValidPhoneNumber(s)) {
				System.out.println("the given phone number is valid");
			}
				else {
				System.out.println("the given phone number is invalid");
				}
			}
		catch(Exception e){
			System.out.println("Exception occurred: " + e.getMessage());

		}
		finally {
			System.out.println("the phone number is "+ s);
		}
	}
	public static boolean isValidPhoneNumber(String number) {
		
		return number != null && number.length() == 10 && number.matches("[0-9]+") && number.charAt(0) == '9';
	}
	
}
