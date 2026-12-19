package basicprogram;
import java.util.*;

public class SwapUsing3rdVariable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String a;
		String b;
		String temp;
		System.out.print("Enter A value :");
		a=sc.nextLine();
		System.out.print("Enter B value :");
		b=sc.nextLine();
		//swapping
		temp=a;
		a=b;
		b=temp;
		System.out.println("A value:"+a);
		System.out.println("B value:"+b);
		
		sc.close();
	}

}
