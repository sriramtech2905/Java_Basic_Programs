package forloop;

import java.util.Scanner;

public class TableWithoutMultiplyOperator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Table: ");
		int table= sc.nextInt();
		System.out.print("Enter End value: ");
		int end= sc.nextInt();
		System.out.println(table +" Table :");
		int result=0;
		for(int i=1;i<=end;i++) {
				result=result+table;
				System.out.println(table+" * "+i+" = "+ result);
		}
		sc.close();
	}

}
