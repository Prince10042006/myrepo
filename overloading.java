abstract class Animal {
    abstract void sound();
    void sleep() {
        System.out.println("Animal is sleeping");
    }
}
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
    void sound(String mood) {
        System.out.println("Dog barks in a " + mood + " mood");
    }
}
public class overloading {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
        d.sound("happy");
        d.sleep();
    }
}