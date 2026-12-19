package forloop;

import java.util.Scanner;

public class UserDesiredTable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Table: ");
		int table= sc.nextInt();
		System.out.print("Enter End value: ");
		int end= sc.nextInt();
		System.out.println(table+" Table :");
		for(int i=1;i<=end;i++) {
			System.out.println(table+" * "+i+" = "+ table*i);	
		}
		sc.close();
	}
}
