package forloop;

public class QuotientOf85By5 {

	public static void main(String[] args) {
		int dividend=85;
		int divisor=5;
		int quotient=0;
		while(dividend>=divisor) {
			dividend=dividend-divisor;
			quotient++;	
		}
		System.out.print("Quotient of 85 by 5 : "+quotient);
	}

}
