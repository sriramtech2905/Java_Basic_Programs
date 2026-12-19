package if_else_statement;

import java.util.Scanner;

public class SmallestOf2Number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a;
		int b;
		System.out.print("Enter A value :");
		a=sc.nextInt();
		System.out.print("Enter B value :");
		b=sc.nextInt();
		if(a<b) {
			System.out.println("A is smallest");
		}
		else {
			System.out.println("B is smallest");
		}
		sc.close();

	}

}
