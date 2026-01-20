class Mobile {
    static String name = "Nimesh";
    String address = "";

    public static void displayName() {
        // not allowed
        // System.out.println(name + "has address of : " + address);
        System.out.println(name);

    }

    public void displayName1() {
        System.out.println(name);
    }

    public Mobile() {
        System.out.println("constructor");
    }

    static {
        String name = "Nimmydon";
        System.out.println(name);
    }
}

class AnotherMobile {

}

public class Chapter12 {
    public static void main(String[] args) {

        System.out.println(Mobile.name);
        Mobile.name = "Niket";
        System.out.println(Mobile.name);
        Mobile.displayName();
            Mobile mb = new Mobile();


    
    }

}
