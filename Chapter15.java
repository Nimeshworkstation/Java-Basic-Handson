interface Father {
    String fname = "Father's Name";

    public String getfatherName();
}

interface Mother {
    String mname = "Mother's Name";

    public String getMotherName();
}

class Son implements Father, Mother {
    void printNames() {
    }

    public String getfatherName() {

        return fname;
    }

    public String getMotherName() {

        return mname;
    }
}

public class Chapter15 {
    public static void main(String[] args) {

        Son nimesh = new Son();
        System.out.println(nimesh.getfatherName());
        System.out.println(nimesh.getMotherName());
    }

}
