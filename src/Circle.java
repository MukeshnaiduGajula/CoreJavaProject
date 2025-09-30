
public class Circle {
	 public void areaOfCircle(double r) {
		 double pi = Math.PI;
	     double area = pi * r * r;
	     System.out.println("Area Of Circle is: " + area);
	 }
	 
	 public static void main(String[] args) {
	        Circle c = new Circle();
	        c.areaOfCircle(5.0);
	 }
}
