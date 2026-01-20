import java.util.ArrayList;
import java.util.Enumeration;

class Fruits {
    String name;
    String color;
    int price;
}

public class Chapter10 {
    public static void main(String[] args) {
        // ArrayList<String> fruits = new ArrayList<String>();
        // fruits.add("Apple");
        // for (String i : fruits) {
        // System.out.println(i);
        // }

        Fruits[] fruits = new Fruits[5];
        for (int i = 0; i < 5; i++) {
            fruits[i] = new Fruits();
            fruits[i].name = "Demo";
            fruits[i].color = "Red";
            fruits[i].price = 55;
        }

        int[][] arr = new int[3][];
        arr[0] = new int[3];
        arr[1] = new int[2];
        arr[2] = new int[1];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = 4;
            }

        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }

}
