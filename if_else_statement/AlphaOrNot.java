package if_else_statement;
import java.util.Scanner;
public class AlphaOrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char ch;
		System.out.print("Enter a character :");
		ch = sc.next().charAt(0);
		int ascii = ch;
		if ((ascii >= 65 && ascii <= 90) || (ascii >= 97 && ascii <= 122)) {
            System.out.println(ch + " is an alphabet");
        } else {
            System.out.println(ch + " is not an alphabet");
        }
		sc.close();
	}

}
