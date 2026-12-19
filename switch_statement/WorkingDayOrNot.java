package switch_statement;

import java.util.Scanner;

public class WorkingDayOrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		System.out.print("Enter a number :");
		num=sc.nextInt();
		switch(num) {
		case 1:
			System.out.println("SUNDAY IS NOT A WORKING DAY");
			break;
		case 2:
			System.out.println("MONDAY IS WORKING DAY");
			break;
		case 3:
			System.out.println("TUESDAY IS WORKING DAY");
			break;
		case 4:
			System.out.println("WEDNESDAY IS WORKING DAY");
			break;
		case 5:
			System.out.println("THURSDAY IS WORKING DAY");
			break;
		case 6:
			System.out.println("FRIDAY IS WORKING DAY");
			break;
		case 7:
			System.out.println("SATURDAY IS WORKING DAY");
			break;
		default:
			System.out.println("Enter valid number (1-7)");
			break;
		}
		sc.close();
	}
}
