package forloop;

import java.util.Scanner;

public class ProductOfNaturalNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number (start) : ");
		int num1 = sc.nextInt();
		System.out.print("Enter a number (end) : ");
		int num2 = sc.nextInt();
		long product=1;
		
		for(int i=num1;i<=num2;i++) {
			product= product*i;
		}
		System.out.println("Product of the natural numbers is : "+product);
		sc.close();
	}

}
