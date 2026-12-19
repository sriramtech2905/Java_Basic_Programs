package if_else_statement;

import java.util.Scanner;

public class LastDigit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		System.out.print("Enter a value :");
		num=sc.nextInt();
		int last_digit = num%10;
		System.out.println("Last digit:"+ last_digit);
		sc.close();
	}
}
