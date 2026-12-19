package switch_statement;
import java.util.*;

public class SeasonByMonthName {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month name: ");
        String month = sc.nextLine().toUpperCase();

        switch (month) {
            case "DECEMBER":
            case "JANUARY":
            case "FEBRUARY":
                System.out.println("Winter");
                break;

            case "MARCH":
            case "APRIL":
            case "MAY":
                System.out.println("Summer");
                break;

            case "JUNE":
            case "JULY":
            case "AUGUST":
                System.out.println("Rainy");
                break;

            case "SEPTEMBER":
            case "OCTOBER": 
            case "NOVEMBER":
                System.out.println("Spring");
                break;

            default:
                System.out.println("Invalid month name! Please enter a valid month (e.g., January).");
                break;
        }

        sc.close();
    }

}
