package Ass;

public class Square {
    
    public void areaOfSquare(double s) {
        double area = s * s;
        System.out.println("Area of square is: " + area);
    }
    
    public class Rectangle extends Square {
        
        public void areaOfRectangle(double h, double w) {
            double area = h * w;
            System.out.println("Area of rectangle is: " + area);
        }
    }
    
    public static void main(String[] args) {
        Square square = new Square();
        square.areaOfSquare(5);
        
        Rectangle rectangle = new Square().new Rectangle();
        rectangle.areaOfRectangle(4, 6);
    }
}
