public class Chapter7 {
    public static void main(String[] args) {
        // for (int i = 0; i <= 20; i += 2) {
        // System.out.println(i);
        // }
        // int i = 0;
        // while (i < 20) {
        // System.out.println("The value of I is " + i);
        // i++;
        // }
        // System.out.println("Bye" + i);
        // int i = 0;
        // while (i <= 4) {
        // int j = 0;
        // System.out.println("=================HI=================================");
        // while (j < 4) {
        // System.out.println("Hello");
        // j++;
        // }
        // i++;
        // }
        // do {
        // System.out.println("this is executed even if condition is false");
        // } while (i < 0);
        for (int i = 1; i < 4; i++) {
            System.out.println("DAY   " + i);
            for (int j = 1; j < 10; j++) {
                System.out.println("     " + (j + 9));
            }
        }
    }

}
