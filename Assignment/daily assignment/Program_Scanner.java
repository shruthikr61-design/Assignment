
import java.util.Scanner;

public class Program_Scanner {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Enter array size
        System.out.println("Enter size of array");
        int size = sc.nextInt();

        // Create array
        int arr[] = new int[size];

        // Read array elements
        for (int i = 0; i < size; i++) {
            System.out.println("Enter element " + (i + 1));
            arr[i] = sc.nextInt();
        }

        // Calculate sum
        int sum = 0;

        for (int i = 0; i < size; i++) {
            sum = sum + arr[i];
        }

        // Display sum
        System.out.println("Sum:" + sum);

        sc.close();
    }





	}

