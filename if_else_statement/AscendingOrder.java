package if_else_statement;

import java.util.Scanner;

public class AscendingOrder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a;
		int b;
		int c;
		System.out.print("Enter A value :");
		a=sc.nextInt();
		System.out.print("Enter B value :");
		b=sc.nextInt();
		System.out.print("Enter C value :");
		c=sc.nextInt();
		
		int temp;
		if (a > b) {
            temp = a;
            a = b;
            b = temp;
        }//a = 10 b = 25 c = 18
        if (a > c) {
            temp = a;
            a = c;
            c = temp;
        }//a = 10 b = 25 c = 18
        if (b > c) {
            temp = b;
            b = c;
            c = temp;
        }
        System.out.println("Ascending order: " + a + ", " + b + ", " + c);
        sc.close();
	}
}
