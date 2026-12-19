package if_else_statement;

import java.util.Scanner;

public class MidOf3Numbers {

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
		
		 if ((a >= b && a <= c) || (a <= b && a >= c)) {
	            System.out.println("Middle number is: " + a);
	     }
		 else if ((b >= a && b <= c) || (b <= a && b >= c)) {
	            System.out.println("Middle number is: " + b);
	     }
		 else {
	            System.out.println("Middle number is: " + c);
	     }
		 sc.close();
	}

}
