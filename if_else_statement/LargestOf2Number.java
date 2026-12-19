package if_else_statement;

import java.util.Scanner;

public class LargestOf2Number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a;
		int b;
		System.out.print("Enter A value :");
		a=sc.nextInt();
		System.out.print("Enter B value :");
		b=sc.nextInt();
		if(a<b) {
			System.out.println("B is largest");
		}
		else {
			System.out.println("A is largest");
		}
		sc.close();

	}

}
