import java.time.LocalTime;

public class Chapter5 {
    public static void main(String[] args) {
        LocalTime timenow = LocalTime.now();
        System.out.println(timenow);

        int hour = timenow.getHour();

        if (hour > 12) {
            System.out.println("Good Afternoon");
        }

        if (hour < 12) {
            System.out.println("Good Morning");
        } else {
            System.out.println("Good Afternoon");
        }

        if (hour > 20) {
            System.out.println("Good Night");
        } else if (hour > 17) {
            System.out.println("Good Evening");
        } else if (hour > 12) {
            System.out.println("Good Afternoon");
        } else {
            System.out.println("Good Morning");
        }

        int num1 = 15;
        int num2 = 20;
        String result = (num1 > num2) ? "Number1 is greater" : "Number2 is greater";
        System.out.println(result);
    }

}
