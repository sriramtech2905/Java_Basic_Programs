package basicprogram;

import java.util.Scanner;

public class SmallestOf3Numbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a;
		int b;
		int c;
		System.out.print("Enter A value :");
		a=sc.nextInt();
		System.out.print("Enter B value :");
		b=sc.nextInt();
		System.out.print("Enter C value :");
		c=sc.nextInt();
		if(a<b && a<c) {
			System.out.println("A is Smallest");
		}
		else if(b<a && b<c) {
			System.out.println("B is Smallest");
		}
		else {
			System.out.println("C is Smallest");
		}
		sc.close();

	}

}
