package forloop;

import java.util.Scanner;

public class SummationOfDivisibleBy5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number (start) : ");
		int num1 = sc.nextInt();
		System.out.print("Enter a number (end) : ");
		int num2 = sc.nextInt();
		
		int sum=0;
		for(int i=num1;i<=num2;i++) {
			if(i%5==0) {
				sum=sum+i;
			}
		}
		System.out.println("Summation of 5 Divisible's :"+sum);
		sc.close();
	}

}
