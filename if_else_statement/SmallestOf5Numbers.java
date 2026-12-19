package if_else_statement;

import java.util.Scanner;

public class SmallestOf5Numbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a;
		int b;
		int c;
		int d;
		int e;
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
		int min = a;
        if(b < min)
        	min = b;
        if(c < min)
        	min = c;
        if(d < min)
        	min = d;
        if(e < min)
        	min = e;

        System.out.println("Smallest number is: " + min);
        sc.close();

	}

}
