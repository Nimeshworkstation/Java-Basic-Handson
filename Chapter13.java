class Student {

    public Student() {
        name = "Nimesh";
        address = "lalbandi";
        age = 30;

    }

    private String name;
    private String address;
    private int age;

    public void setName(String name, Student std) {
        Student std1 = std;
        std1.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return this.name;
    }

    public String getAddress() {
        return this.address;
    }

    public int getAge() {
        return this.age;
    }
}

public class Chapter13 {
    public static void main(String[] args) {
        Student std1 = new Student();
        std1.setName("Niket", std1);
        System.out.println(std1.getName());

    }

}
