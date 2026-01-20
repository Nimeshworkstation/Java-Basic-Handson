class Father {
    public Father(int money) {
        System.out.println(" I am father's parameterized constructor");
        System.out.println(" Son gave me money of : " + money);
    }

    public Father() {
        System.out.println(" I am father's default  constructor");
    }

}

class Son extends Father {

    public Son() {
        System.out.println("This is son default constructor");
    }
    public Son(int money) {
        super(money);
        System.out.println("This is son constructor");
    }

}

public class Chapter16 {
    public static void main(String[] args) {

        Son nimesh = new Son();
    }

}
