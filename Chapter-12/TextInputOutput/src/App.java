import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        
        File file = new File("Exercise12_15.txt");
        if (file.exists()) {
            System.out.println("File already exists");
            System.exit(1);
        }

        PrintWriter output = new PrintWriter(file);
        Random rng = new Random();
        for (int i = 0; i < 100; i++) {
            output.print(rng.nextInt(100) + " ");
        }
        output.close();

        Scanner input = new Scanner(file);
        int[] intArray = new int[100];
        for (int i = 0; i < 100; i++) {
            intArray[i] = input.nextInt();
        }
        input.close();

        intArray = sort(intArray);
        for (int i = 0; i < intArray.length; i++)
            System.out.print(intArray[i] + " ");

    }

    public static int[] sort(int[] intArray) {
        for (int i = 0; i < intArray.length; i++) {
            for (int j = 0; j < intArray.length; j++) {
                if (intArray[i] < intArray[j]) {
                    int temp = intArray[i];
                    intArray[i] = intArray[j];
                    intArray[j] = temp;
                }
            }
        }
        return intArray;
    }
}
