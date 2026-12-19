package forloop;

import java.util.Scanner;

public class RemainderWithoutOperator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter dividend (number to divide) : ");
		int dividend = sc.nextInt();
		System.out.print("Enter divisor (number to divide by) : ");
		int divisor = sc.nextInt();
		
		
		while(dividend>=divisor) {
			dividend=dividend-divisor;
		}
		System.out.print("Remainder: "+dividend);
		sc.close();

	}

}
