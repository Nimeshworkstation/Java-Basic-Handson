class NRB {
    public int calculator(int amount) {
        return amount + 500;
    }

}

class NICASIA extends NRB {

    public int Advcalculator(int amount) {
        int value = calculator(amount);
        return value + 500;

    }
}

public class Chapter14 {
    public static void main(String[] args) {
        NICASIA n1 = new NICASIA();
        int finalamount = n1.Advcalculator(500);
        System.out.println(finalamount);
        System.out.println(n1.calculator(200));

    }

}
