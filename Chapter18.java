abstract class Animal {

    String name;
    String color;
    String sound;

    public abstract void setSound(String sound);

    public abstract String getSound();

    public void setName(String Name) {
        this.name = Name;

    };

    public void setColor(String color) {
        this.color = color;
    }

    public String getName() {
        return this.name;
    }

    public String getColor() {

        return this.color;
    }

}

class Dog extends Animal {

    public void setSound(String sound) {
        this.sound = sound;
    }

    public String getSound() {
        return this.sound;
    }

}

class Cat extends Animal {

    public void setSound(String sound) {
        this.sound = sound;
    }

    public String getSound() {
        return this.sound;
    }

}

public class Chapter18 {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.setName("Tyson");
        dog.setColor("Brown");
        dog.setSound("Bhau Bhau RAlf Ralf");

        System.out.println(dog.getName() + " has color of " + dog.getColor() + " and has sound of " + dog.getSound());

    }

}
