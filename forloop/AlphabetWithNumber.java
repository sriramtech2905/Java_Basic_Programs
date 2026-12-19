package forloop;
import java.util.*;

public class AlphabetWithNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number to print Alphabet: ");
		int num = sc.nextInt();
		char letter='A';
		for(int i=1;i<num;i++) {
			letter++;
		}
		System.out.println("Alphabet: "+letter);
		sc.close();
	}

}
