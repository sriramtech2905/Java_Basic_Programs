package forloop;
import java.util.*;

public class TwoTable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter End value: ");
		int end= sc.nextInt();
		System.out.println("2 Table :");
		for(int i=1;i<=end;i++) {
			System.out.println("2 * "+i+" = "+ 2*i);	
		}
		sc.close();
	}
}
