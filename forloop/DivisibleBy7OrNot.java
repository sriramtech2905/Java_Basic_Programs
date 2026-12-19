package forloop;

import java.util.Scanner;

public class DivisibleBy7OrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num= sc.nextInt();
		
		while(num>=7) {
			num=num-7;
		}
		if(num==0) {
			System.out.println("Yes, It is divisible by 7");
		}
		else {
			System.out.println("No, It is not divisible by 7");
		}
		sc.close();
	}
}
