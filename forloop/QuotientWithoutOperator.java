package forloop;
import java.util.*;

public class QuotientWithoutOperator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter dividend (number to divide) : ");
		int dividend = sc.nextInt();
		System.out.print("Enter divisor (number to divide by) : ");
		int divisor = sc.nextInt();
		int quotient=0;
		
		while(dividend>=divisor) {
			dividend=dividend-divisor;
			quotient++;
		}
		System.out.print("Quotient of 85 by 5 : "+quotient);
		sc.close();
	}

}
