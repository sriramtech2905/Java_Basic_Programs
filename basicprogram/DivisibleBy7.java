package basicprogram;

import java.util.Scanner;

public class DivisibleBy7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		System.out.print("Enter a value :");
		num=sc.nextInt();
		if(num%7==0) {
			System.out.println("Divisible by 7");
		}
		else {
			System.out.println("Not Divisible by 7");
		}
		sc.close();

	}

}
