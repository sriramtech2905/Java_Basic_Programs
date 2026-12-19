package conditionalstatement;

import java.util.Scanner;

public class GreatestOf7NumbersUsingOperator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a;
		int b;
		int c;
		int d;
		int e;
		int f;
		int g;
		System.out.print("Enter A value :");
		a=sc.nextInt();
		System.out.print("Enter B value :");
		b=sc.nextInt();
		System.out.print("Enter C value :");
		c=sc.nextInt();
		System.out.print("Enter D value :");
		d=sc.nextInt();
		System.out.print("Enter E value :");
		e=sc.nextInt();
		System.out.print("Enter F value :");
		f=sc.nextInt();
		System.out.print("Enter G value :");
		g=sc.nextInt();
		
		int max = (a > b) ? a : b;
        max = (max > c) ? max : c;
        max = (max > d) ? max : d;
        max = (max > e) ? max : e;
        max = (max > f) ? max : f;
        max = (max > g) ? max : g;

        System.out.println("Greatest number is: " + max);
        sc.close();
        
	}

}
