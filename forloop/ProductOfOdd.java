	package forloop;

import java.util.Scanner;

public class ProductOfOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number (start) : ");
		int num1 = sc.nextInt();
		System.out.print("Enter a number (end) : ");
		int num2 = sc.nextInt();
		int product=1;
		for(int i=num1;i<=num2;i++) {
			if(i%2!=0) {
				product=product*i;
			}
		}
		System.out.println("Product of Odd Number: "+product);
		sc.close();

	}

}
