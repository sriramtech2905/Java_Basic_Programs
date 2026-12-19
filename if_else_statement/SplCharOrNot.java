package if_else_statement;

import java.util.Scanner;

public class SplCharOrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char ch;
		System.out.print("Enter a character :");
		ch = sc.next().charAt(0);
		if ((ch >= 65 && ch <= 90) || (ch >= 97 && ch <= 122) || (ch >= 48 && ch <= 57)) {
            System.out.println(ch + " is NOT a special character.");
        } else {
            System.out.println(ch + " is a special character.");
        }
		sc.close();
	}

}
