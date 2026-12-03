import java.util.Scanner;

public class App {
    public static void main(String[] args) {
       
        Scanner input = new Scanner(System.in);

        System.out.print("Enter three side lengths for a triangle: ");
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        System.out.print("Enter a color for the triangle: ");
        String color = input.next();

        System.out.print("Enter either true or false for whether the triangle should be filled in or not: ");
        boolean filled = input.nextBoolean();

        Triangle t = new Triangle(side1, side2, side3, color, filled);

        System.out.println(t.toString() + " was created on " + t.getDateCreated());
        System.out.println("The triangle is " + t.getColor() + " and is filled: " + t.isFilled());
        System.out.println("The triangle's area is " + t.getArea() + " and it's perimeter is " + t.getPerimeter());
    }
}
