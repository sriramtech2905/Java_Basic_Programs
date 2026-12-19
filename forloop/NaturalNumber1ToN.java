package forloop;
import java.util.*;

public class NaturalNumber1ToN {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num = sc.nextInt();
		
		System.out.println("--FOR LOOP--");
		for(int i=1;i<=num;i++) {
			System.out.println(i);
		}
		sc.close();
	}

}
