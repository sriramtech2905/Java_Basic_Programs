package if_else_statement;

import java.util.Scanner;

public class AsciiEvenOrOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char ch;
		System.out.print("Enter a character :");
		ch = sc.next().charAt(0);
		if(ch%2==0) {
			System.out.println("Even number");
		}
		else {
			System.out.println("Odd number");
			sc.close();
		}
	}
}
	
