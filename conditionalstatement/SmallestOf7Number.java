package conditionalstatement;

import java.util.Scanner;

public class SmallestOf7Number {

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
		int min = a;
        if(b < min)
        	min = b;
        if(c < min)
        	min = c;
        if(d < min)
        	min = d;
        if(e < min)
        	min = e;
        if(f < min)
        	min = f;
        if(g < min)
        	min = g;

        System.out.println("Smallest number is: " + min);
        sc.close();

	}

}
