import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        
        Random rng = new Random();
        Scanner input = new Scanner(System.in);

        int[] intArray = new int[100];
        for (int i = 0; i < intArray.length; i++) {
            intArray[i] = rng.nextInt(100);
        }

        // Infinite loop
        while (true) {
            int index = prompt(input);
            try {
                System.out.println(intArray[index]);
            }
            catch (ArrayIndexOutOfBoundsException ex) {
                System.out.println("Out of Bounds");
            }
        }

    }

    public static int prompt(Scanner input) {

        System.out.print("Enter an index: ");
        int index = input.nextInt();

        return index;

    }
}
