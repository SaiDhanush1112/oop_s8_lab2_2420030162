package basic;
import java.util.*;
public class Alphabet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a character: ");
        String input = scanner.next();

        if (input.length() == 1 && Character.isLetter(input.charAt(0))) {
            System.out.println("'" + input + "' is a valid alphabetic character.");
        } else {
            System.out.println("'" + input + "' is not a valid alphabetic character.");
        }

        scanner.close();
	}

}
