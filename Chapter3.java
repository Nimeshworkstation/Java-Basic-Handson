public class Chapter3 {
    public static void main(String[] args) {
        int a = 20;
        int b = 7;

        int sum = a + b;
        System.out.println("a + b = " + sum);

        int difference = a - b;
        System.out.println("a - b = " + difference);

        int product = a * b;
        System.out.println("a * b = " + product);

        int quotient = a / b;
        System.out.println("a / b = " + quotient);

        int remainder = a % b;
        System.out.println("a % b = " + remainder);

        double x = 20.0;
        double y = 7.0;
        double div = x / y;
        System.out.println("x / y = " + div);

        a += 1;
        System.out.println(a);
        int postinc = a++;
        int preinc = ++a;
        System.out.println(postinc);
        System.out.println(preinc);
    }

}
