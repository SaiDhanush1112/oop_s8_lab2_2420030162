package basic;

import java.util.*;

public class Vowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a character: ");
        String input = scanner.next();

        if (input.length() == 1 && Character.isLetter(input.charAt(0))) {
            char ch = Character.toLowerCase(input.charAt(0));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("Vowel");
            } else {
                System.out.println("Not a vowel");
            }
        } else {
            System.out.println("Invalid input. Please enter a single alphabetic character.");
        }

        scanner.close();
	}

}
