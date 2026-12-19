package switch_statement;

import java.util.Scanner;

public class VowelOrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String ch;
		System.out.print("Enter a character :");
		ch = sc.nextLine().toLowerCase();
		switch(ch) {
		case "a":
			System.out.println("It is a vowel");
			break;
		case "e":
			System.out.println("It is a vowel");
			break;
		case "i":
			System.out.println("It is a vowel");
			break;
		case "o":
			System.out.println("It is a vowel");
			break;
		case "u":
			System.out.println("It is a vowel");
			break;
		default:
			System.out.println("It is not a vowel");
			break;
		}
		sc.close();

	}

}
