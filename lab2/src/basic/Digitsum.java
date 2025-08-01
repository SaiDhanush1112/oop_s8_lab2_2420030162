package basic;
import java.util.*;
public class Digitsum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String input = scanner.next();

        if (input.matches("\\d+")) {
            int sum = 0;
            for (int i = 0; i < input.length(); i++) {
                sum += Character.getNumericValue(input.charAt(i));
            }

            System.out.println("Sum of digits: " + sum);
            if (sum % 5 == 0) {
                System.out.println("The digit sum is divisible by 5.");
            } else {
                System.out.println("The digit sum is not divisible by 5.");
            }
        } else {
            System.out.println("Invalid input. Please enter a positive integer.");
        }

        scanner.close();
	}

}
