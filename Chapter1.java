public class Chapter1 {
    public static void main(String[] args) {
        System.out.println("hello" + "world");
        System.out.println(7 + 9);
        System.out.println(7 + "7");
        System.out.println("7" + 7);
        int numInt = -999999;
        short numShort = 99;
        byte numByte = 5;
        long numLong = 777777777;
        char varChar = 'a';
        String name = "Nimesh";
        float numFloat = 2.3333000f;
        double numDobule = 5.889887768988;
        boolean loggedIn = true;
        // Numeric types
        System.out.println("int: " + numInt);
        System.out.println("short: " + numShort);
        System.out.println("byte: " + numByte);
        System.out.println("long: " + numLong);
        System.out.println("float: " + numFloat);
        System.out.println("double: " + numDobule);

        // Character and String types
        System.out.println("char: " + varChar);
        System.out.println("String: " + name);

        // You can also print them all in one go if needed
        System.out.println("\nAll variables:");
        System.out.println("numInt = " + numInt + ", numShort = " + numShort +
                ", numByte = " + numByte + ", numLong = " + numLong);
        System.out.println("numFloat = " + numFloat + ", numDouble = " + numDobule);
        System.out.println("varChar = " + varChar + ", name = " + name);
        System.out.println(5_00_0000);
        char c = 'a';
        c++;
        System.out.println(c);

    }

}
