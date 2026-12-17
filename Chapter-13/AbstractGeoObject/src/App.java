import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Please enter 3 lenghts for the sides of a triangle: ");
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        System.out.print("Please enter a color for the triangle: ");
        String color = input.next();

        System.out.println("Would you like the triangle to be filled in?" + 
            "\n(true) = Yes" +
            "\n(false) = No"
        );
        boolean filled = input.nextBoolean();

        GeometricObject geoObject = new Triangle(side1, side2, side3, color, filled);

        System.out.println(geoObject);
        System.out.println("Perimeter: " + geoObject.getPerimeter());
        System.out.println("Area: " + geoObject.getArea());

        input.close();
    }
}
