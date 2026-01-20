class Car {
    String model;
    String brand;
    String color;
    double price;

    public Car(String name) {
        System.out.println("I am initialized");
        this.model = name;
        this.brand = "";
        this.color = "";
        this.price = 0;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getBrand() {
        return this.brand;
    }

    public String getColor() {
        return this.color;
    }

    public double getPrice() {
        return this.price;
    }

}

class FWD extends Car {
    int numofWheels;

    public FWD(String model, int num) {
        super(model);
        System.out.println("I am constructor of FWD");
        this.numofWheels = num;
    }

    public void display(String brand) {

        setBrand(brand);
        System.out.println(getBrand());
    }

    public void display(String brand, String color) {
        setBrand(brand);
        setColor(color);
        System.out.println(getBrand() + " has color of " + getColor());
    }
}

public class Chapter8 {
    public static void main(String[] args) {
        FWD car1 = new FWD("JVM-JRE", 4);
        car1.display("Mercedes");
        car1.display(" BMW", "RED");

    }

}
