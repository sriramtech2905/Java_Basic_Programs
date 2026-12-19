package forloop;

import java.util.Scanner;

public class EvenBetweenNaturalNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number (start) : ");
		int num1 = sc.nextInt();
		System.out.print("Enter a number (end) : ");
		int num2 = sc.nextInt();
		for(int i=num1;i<=num2;i++) {
			if(i%2==0) {
				System.out.println("Even Number: "+i);
			}
		}
		sc.close();
	}

}
