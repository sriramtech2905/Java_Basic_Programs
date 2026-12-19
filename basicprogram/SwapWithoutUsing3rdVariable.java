package basicprogram;

import java.util.Scanner;

public class SwapWithoutUsing3rdVariable {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a;
		int b;
		System.out.print("Enter A value :");
		a=sc.nextInt();
		System.out.print("Enter B value :");
		b=sc.nextInt();
		//swapping
		a = a + b;
        b = a - b;
        a = a - b;
		System.out.println("A value:"+a);
		System.out.println("B value:"+b);
		sc.close();
	}
}
