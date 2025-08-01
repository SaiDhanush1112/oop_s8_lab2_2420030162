package basic;
import java.util.*;
public class Perfectnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scanner = new Scanner(System.in);
	        try {
	            System.out.print("Enter a number to check if it's a perfect number: ");
	            int num = scanner.nextInt();

	            if (num > 0) {
	                int sum = 0;
	                for (int i = 1; i < num; i++) {
	                    if (num % i == 0) {
	                        sum += i;
	                    }
	                }

	                if (sum == num) {
	                    System.out.println(num + " is a perfect number.");
	                } else {
	                    System.out.println(num + " is not a perfect number.");
	                }
	            } else {
	                System.out.println("Please enter a positive number.");
	            }
	        } catch (Exception e) {
	            System.out.println("Invalid input. Please enter an integer.");
	        }

	        scanner.close();
	}

}
