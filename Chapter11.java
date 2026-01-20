public class Chapter11 {
    public static void main(String[] args) {

        String fname = new String();
        String lname;

        System.out.println(fname + " has length of : " + fname.length());
        // System.out.println(lname + " has length of : " + lname.length());

        String a = "cat";
        String b = "cat";
        String c = new String("cat");
        String d = new String("cat");

        System.out.println(a == b);
        System.out.println(c == d);
        System.out.println(c == b);

        StringBuffer name = new StringBuffer("Nimesh");
        System.out.println(name);
        name.append(" Ghimire");
        System.out.println(name);
        String fullname = name.toString();
        System.out.println(fullname);

    }

}
