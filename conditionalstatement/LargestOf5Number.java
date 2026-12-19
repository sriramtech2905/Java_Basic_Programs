package conditionalstatement;

import java.util.Scanner;

public class LargestOf5Number {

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
		int max = a;
        if(b > max)
        	max = b;
        if(c > max)
        	max = c;
        if(d > max)
        	max = d;
        if(e > max)
        	max = e;

        System.out.println("Largest number is: " + max);
        sc.close();

	}

}
