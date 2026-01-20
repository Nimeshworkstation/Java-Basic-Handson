import java.util.Scanner;

public class Chapter6 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the number");
        int day = (int) scan.nextInt();
        switch (day) {
            case 1:
                System.out.println("Sunday - Weekend");
                break;
            case 2:
                System.out.println("Monday - Weekday");
                break;
            case 3:
                System.out.println("Tuesday - Weekday");
                break;
            case 4:
                System.out.println("Wednesday - Weekday");
                break;
            case 5:
                System.out.println("Thursday - Weekday");
                break;
            case 6:
                System.out.println("Friday - Weekday");
                break;
            case 7:
                System.out.println("Saturday - Weekend");
                break;
            default:
                System.out.println("Invalid input! Please enter a number between 1 and 7.");

        }
        System.out.println("Enter the day: ");
        String days = scan.nextLine();
        String formated = days.strip().toLowerCase();
        switch (formated) {
            case "mon", "tue", "wed", "thru", "fri":
                System.out.println("Working Days..");
                break;
            case "sat", "sun":
                System.out.println("WeekEnd!! Hurray ");
            default:
                System.out.println("Wrong day provided..");

        }
        System.out.println("Enter the day: ");
        String daye = scan.nextLine();
        String formatted = daye.strip().toLowerCase();
        switch (formatted) {
            case "mon", "tue", "wed", "thru", "fri" -> System.out.println("Working Days..");
            case "sat", "sun" -> System.out.println("WeekEnd!! Hurray ");
            default -> System.out.println("Wrong day provided..");

        }

        System.out.println("Enter the day: ");
        String dayy = scan.nextLine();
        String formatedd = dayy.strip().toLowerCase();
        String printstatement = switch (formatedd) {
            case "mon", "tue", "wed", "thru", "fri":
                yield "Working Days..";
            case "sat", "sun":
                yield "Weekend !! Hurray ";
            default:
                yield "Wrong day provided..";

        };
        System.out.println(printstatement);
        scan.close();

    }

}
