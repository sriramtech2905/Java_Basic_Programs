package if_else_statement;

import java.util.Scanner;

public class LastDigit5OrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		System.out.print("Enter a value :");
		num=sc.nextInt();
		if(num%10 == 5) {
			System.out.println("The last digit is 5");
		}
		else {
			System.out.println("The last digit is not 5");
		}
		sc.close();
	}

}
