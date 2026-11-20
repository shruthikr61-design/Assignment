

public class Program_WrapperClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // 1. Check whether '7' is a digit
        char ch1 = '7';
        boolean result1 = Character.isDigit(ch1);

        // 2. Check whether 'A' is a letter
        char ch2 = 'A';
        boolean result2 = Character.isLetter(ch2);

        // 3. Convert 'b' to uppercase
        char ch3 = 'b';
        char result3 = Character.toUpperCase(ch3);

        // 4. Print the results
        System.out.println("Is '7' a digit? " + result1);
        System.out.println("Is 'A' a letter? " + result2);
        System.out.println("Uppercase of 'b': " + result3);
    }




	}